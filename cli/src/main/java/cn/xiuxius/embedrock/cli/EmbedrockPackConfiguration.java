package cn.xiuxius.embedrock.cli;

import cn.xiuxius.embedrock.*;
import cn.xiuxius.embedrock.exception.EmbedrockIllegalArgumentException;
import cn.xiuxius.embedrock.ext.EmbedrockExtension;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Configuration
@RequiredArgsConstructor
@Slf4j
public class EmbedrockPackConfiguration {


    private final EmbedrockPackLoader loader;

    @Bean
    public EmbedrockProperties embedrockProperties() {
        return loader.getLoadedPack();
    }

    @Bean
    public GeneralDescription generalDescription(@NotNull EmbedrockProperties p) {
        GeneralDescription generalDescription;
        try {
            generalDescription = new GeneralDescription()
                    .setSpace(p.getGeneral().getSpace())
                    .setId(p.getGeneral().getId())
                    .setDescription(p.getGeneral().getDescription())
                    .setVersion(p.getGeneral().getVersion())
                    .setAuthor(p.getGeneral().getAuthor())
                    .setEmail(p.getGeneral().getEmail())
                    .setWebsite(p.getGeneral().getWebsite())
                    .setSupportExts(p.getGeneral().getSupportExts().stream().map(EmbedrockExtension::fromName).collect(Collectors.toSet()));
        } catch (EmbedrockIllegalArgumentException e) {
            log.error("Invalid embedrock.yml: {}, please check your embedrock-dev.yml :( {}", "general", e.getMessage());
            return null;
        }
        return generalDescription;
    }

    @Bean
    public EmbedrockVariables variables(@NotNull EmbedrockProperties p) {
        EmbedrockVariables variables = new EmbedrockVariables();
        List<Map<String, EmbedrockProperties.Variable>> variablesMap = p.getVariables();
        try {
            for (Map<String, EmbedrockProperties.Variable> variableMap : variablesMap) {
                EmbedrockVariable variable = new EmbedrockVariable();
                for (Map.Entry<String, EmbedrockProperties.Variable> entry : variableMap.entrySet()) {
                    variable.setName(entry.getKey())
                            .setType(VariableType.fromName(entry.getValue().getType()))
                            .setValue(entry.getValue().getValue())
                            .setRequired(entry.getValue().isRequired())
                            .setDescription(entry.getValue().getDescription());
                }
                variables.addVariable(variable);
            }
            return variables;
        } catch (EmbedrockIllegalArgumentException e) {
            log.error("Invalid embedrock-dev.yml: {}, please check your embedrock-dev.yml :( {}", "variables", e.getMessage());
            return null;
        }
    }

    @Bean
    public EmbedrockToolchains toolchains(@NotNull EmbedrockProperties p) {
        EmbedrockToolchains toolchains = new EmbedrockToolchains();
        for (Map.Entry<String, EmbedrockProperties.Toolchain> entry : p.getToolchains().entrySet()) {
            EmbedrockToolchain toolchain = new EmbedrockToolchain()
                    .setName(entry.getKey())
                    .setExecutorType(ExecutorType.fromName(entry.getValue().getExec().getType().getName()))
                    .setPath(Path.of(entry.getValue().getExec().getPath()))
                    .setIoType(ExecutorIOType.fromName(entry.getValue().getOut()));
        }
        return null;
    }

    @Bean
    public EmbedrockTasks tasks(@NotNull EmbedrockProperties p) {
        return null;
    }



    @Bean
    public EmbedrockConfiguration embedrockYamlConfiguration(
            GeneralDescription description,
            EmbedrockVariables variables,
            EmbedrockToolchains toolchains,
            EmbedrockTasks tasks) throws JsonProcessingException {

        EmbedrockYamlConfiguration embedrockYamlConfiguration = new EmbedrockYamlConfiguration()
                .setGeneralDescription(description)
                .setVariables(variables)
                .setToolchains(toolchains)
                .setTasks(tasks);

        ObjectMapper mapper = JsonMapper.builder(new YAMLFactory())
                .propertyNamingStrategy(PropertyNamingStrategies.KEBAB_CASE)
                .configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_ENUMS, true)
                .build();

        String yamlString = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(embedrockYamlConfiguration);
        log.info("Loaded embedrock pack YAML:\n{}", yamlString);
        return embedrockYamlConfiguration;
    }


}
