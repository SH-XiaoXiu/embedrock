package cn.xiuxius.embedrock;

import lombok.Getter;
import org.jetbrains.annotations.NotNull;

@Getter
public enum ExecutorResultType implements EmbedrockConfigurationKeyword{
    SUCCESS("success"),
    FAILURE("failure"),
    WARNING("warning");

    private final String name;

    ExecutorResultType(String name) {
        this.name = name;
    }

    @Override
    public @NotNull String getKeyword() {
        return name;
    }
}
