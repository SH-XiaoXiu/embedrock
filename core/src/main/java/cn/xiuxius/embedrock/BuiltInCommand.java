package cn.xiuxius.embedrock;


import lombok.Getter;
import org.jetbrains.annotations.NotNull;

/**
 * 内置命令
 */
@Getter
public enum BuiltInCommand implements EmbedrockConfigurationKeyword {

    ECHO("echo"),
    EXIT("exit"),
    TOOLCHAIN("toolchain");

    private final String command;

    BuiltInCommand(String command) {
        this.command = command;
    }

    @Override
    public @NotNull String getKeyword() {
        return this.command;
    }
}
