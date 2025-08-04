package cn.xiuxius.embedrock.cli;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.ExitCodeGenerator;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import picocli.CommandLine;
import picocli.CommandLine.Command;

import java.util.concurrent.Callable;


/**
 * @author XiaoXiu
 * @since 2025-08-04
 * @implNote This application is a CLI tool implementation of Embedrock.
 * powered by SpringBoot & Picocli.
 * SpringBoot is provided IOC environment ,DI,
 * plugin loading, lifecycle management, core functional impl, and more.
 * Picocli is provided public command line interface, provides support for higher-level applications such as IDE plug-ins.
 *
 */
@SpringBootApplication(proxyBeanMethods = false)
@RequiredArgsConstructor
@Command(
        name = "Ebrock",
        mixinStandardHelpOptions = true,
        version = "1.0.0",
        description = "This tool is a CLI implementation of Embedrock."
)
public class EmbedrockApplication implements ApplicationRunner, Callable<Integer>, ExitCodeGenerator {

    private final CommandLine.IFactory commandLineFactory;

    private int exitCode = 0;

    /**
     * The main entry point of the application.
     * @param args The command line arguments.
     */
    public static void main(String[] args) {
        int exitCode = SpringApplication.exit(
                SpringApplication.run(EmbedrockApplication.class, args)
        );
        System.exit(exitCode);
    }

    @Override
    public void run(ApplicationArguments args) {
        CommandLine commandLine = new CommandLine(this, commandLineFactory);
        commandLine.setCaseInsensitiveEnumValuesAllowed(true);
        exitCode = commandLine.execute(args.getSourceArgs());
    }

    @Override
    public Integer call() {
        CommandLine.usage(this, System.out);
        return 0;
    }

    @Override
    public int getExitCode() {
        return exitCode;
    }
}
