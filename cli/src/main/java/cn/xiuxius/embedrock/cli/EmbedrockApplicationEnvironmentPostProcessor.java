package cn.xiuxius.embedrock.cli;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.env.EnvironmentPostProcessor;
import org.springframework.core.env.ConfigurableEnvironment;

import java.util.Set;

public class EmbedrockApplicationEnvironmentPostProcessor implements EnvironmentPostProcessor {
    @Override
    public void postProcessEnvironment(ConfigurableEnvironment env, SpringApplication app) {
        String[] args = env.getProperty("nonOptionArgs", String[].class, new String[0]);
        if (args.length > 0) {
            String cmd = args[0];
            if (!needsConfig(cmd)) {
                env.getPropertySources().remove("applicationConfig: [classpath:/application.yml]");
                env.getSystemProperties().put("cli.mode.noconfig", "true");
            }
        }
    }

    private boolean needsConfig(String cmd) {
        return Set.of("process", "deploy").contains(cmd);
    }
}
