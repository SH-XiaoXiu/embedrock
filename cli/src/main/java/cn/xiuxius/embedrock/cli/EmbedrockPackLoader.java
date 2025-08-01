package cn.xiuxius.embedrock.cli;

import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import jakarta.annotation.PostConstruct;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.text.StringSubstitutor;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.Map;

@Slf4j
@Component
@RequiredArgsConstructor
@Data
public class EmbedrockPackLoader {

    private final EmbedrockUserProperties properties;
    private final ResourceLoader resourceLoader;
    private EmbedrockProperties loadedPack;
    @PostConstruct
    public void loadEmbedrockPacks() throws Exception {
        String name = properties.getPack();
        if (name == null || name.isEmpty()) return;

        String[] split = name.split(":");
        if (split.length != 2) {
            log.error("Invalid embedrock pack: {}", name);
            System.exit(1);
        }

        String fullName = split[0];
        String version = split[1];

        String[] nameSplit = fullName.split("\\.");
        String namespace = nameSplit[0];
        String id = String.join(".", Arrays.copyOfRange(nameSplit, 1, nameSplit.length));
        Resource resource = loadPackFromRunDir(namespace, id, version);
        mergePackConfig(resource);
    }


    private Resource loadPackFromRunDir(String namespace, String id, String version) {
        try {
            String userDir = System.getProperty("user.dir");
            Path packPath = Paths.get(userDir, "embedrock", "packs", namespace, id, version, id + ".empk");
            if (!Files.exists(packPath) || !Files.isRegularFile(packPath)) {
                log.error("Embedrock pack not found at: {}.{}:{}", namespace, id, version);
                log.debug("Embedrock pack not found at loc: {}", packPath.toAbsolutePath());
                System.exit(1);
            }
            String location = "file:" + packPath.toAbsolutePath();
            Resource resource = resourceLoader.getResource(location);
            if (!resource.exists()) {
                log.error("Embedrock pack not found (resource) at: {}.{}:{}", namespace, id, version);
                log.debug("Embedrock pack not found (resource) at loc: {}", packPath.toAbsolutePath());
                System.exit(1);
            }
            return resource;
        } catch (Exception e) {
            log.error("Failed to load embedrock pack: {} {} {} {}", namespace, id, version, e.getMessage());
            System.exit(1);
            return null; // never happens
        }
    }

    private void mergePackConfig(Resource resource) throws IOException {
        ObjectMapper mapper = JsonMapper.builder(new YAMLFactory())
                .propertyNamingStrategy(PropertyNamingStrategies.KEBAB_CASE)
                .configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_ENUMS, true)
                .build();

        EmbedrockProperties imported = mapper.readValue(resource.getInputStream(), EmbedrockProperties.class);
        Map<String, String> params = properties.getParams();
        if (params == null) params = Map.of();
        StringSubstitutor substitutor = new StringSubstitutor(params);
        imported.getVariables().forEach(var -> var.forEach((name, variable) -> {
            String value = variable.getValue();
            if (value != null) {
                variable.setValue(substitutor.replace(value));
            }
        }));
        loadedPack = imported;
    }
}
