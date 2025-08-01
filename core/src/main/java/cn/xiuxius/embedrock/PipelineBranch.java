package cn.xiuxius.embedrock;


import lombok.Getter;
import org.jetbrains.annotations.NotNull;

@Getter
public enum PipelineBranch implements EmbedrockConfigurationKeyword {
    LAST_WARNING("last-warning"),
    LAST_FAILURE("last-failure");

    private final String name;


    PipelineBranch(String name) {
        this.name = name;
    }

    @Override
    public @NotNull String getKeyword() {
        return this.name;
    }
}
