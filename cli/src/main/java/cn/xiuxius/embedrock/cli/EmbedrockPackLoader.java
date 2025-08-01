package cn.xiuxius.embedrock.cli;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.apache.commons.text.StringSubstitutor;
import org.springframework.boot.env.YamlPropertySourceLoader;
import org.springframework.core.env.PropertySource;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Component;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class EmbedrockPackLoader {

    private final EmbedrockUserProperties properties;
    private final ResourceLoader resourceLoader;

    @PostConstruct
    public void loadEmbedrockPacks() throws Exception {
        String name = properties.getPack();
        if (name == null || name.isEmpty()) return;

        String[] parts = name.split("\\.");
        if (parts.length < 2) {
            throw new IllegalArgumentException("Invalid import format: " + name + ", expected namespace.id");
        }

        String namespace = String.join(".", Arrays.copyOfRange(parts, 0, parts.length - 1));
        String id = parts[parts.length - 1];

        Resource resource = loadPackFromRunDir(namespace, id);

        YamlPropertySourceLoader loader = new YamlPropertySourceLoader();
        PropertySource<?> yamlSource = loader.load(name, resource).getFirst();
        Map<String, Object> yamlMap = (Map<String, Object>) yamlSource.getSource();

        Object embedrockRaw = yamlMap.get("embedrock");
        if (embedrockRaw instanceof Map<?, ?> embedrockMap) {
            mergePackConfig((Map<String, Object>) embedrockMap);
        }
    }

    private Resource loadPackFromRunDir(String namespace, String id) {
        try {
            String userDir = System.getProperty("user.dir");
            Path packPath = Paths.get(userDir, "embedrock", "packs", namespace, id + ".empk");
            if (!Files.exists(packPath) || !Files.isRegularFile(packPath)) {
                throw new IllegalArgumentException("Embedrock pack not found at: " + packPath.toAbsolutePath());
            }
            String location = "file:" + packPath.toAbsolutePath();
            Resource resource = resourceLoader.getResource(location);
            if (!resource.exists()) {
                throw new IllegalArgumentException("Embedrock pack not found (resource): " + location);
            }
            return resource;
        } catch (Exception e) {
            throw new RuntimeException("Failed to load embedrock pack: " + namespace + "." + id, e);
        }
    }

    private void mergePackConfig(Map<String, Object> importedEmbedrockMap) {
        ObjectMapper mapper = new ObjectMapper(new YAMLFactory());
        mapper.findAndRegisterModules();

        EmbedrockProperties imported = mapper.convertValue(
                Map.of("embedrock", importedEmbedrockMap),
                EmbedrockProperties.class
        );

        Map<String, String> params = properties.getParams();
        if (params == null) params = Map.of();
        StringSubstitutor substitutor = new StringSubstitutor(params);
        imported.getVariables().forEach(var -> var.forEach((name, variable) -> {
            String value = variable.getValue();
            if (value != null) {
                variable.setValue(substitutor.replace(value));
            }
        }));
    }

}
