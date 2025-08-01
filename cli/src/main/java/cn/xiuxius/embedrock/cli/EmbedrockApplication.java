package cn.xiuxius.embedrock.cli;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EmbedrockApplication {

    public static void main(String[] args) {
        int exitCode = SpringApplication.exit(SpringApplication.run(EmbedrockApplication.class, args));
        System.exit(exitCode);
    }

}
