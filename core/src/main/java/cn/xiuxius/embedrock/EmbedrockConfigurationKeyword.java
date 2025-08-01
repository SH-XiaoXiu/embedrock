package cn.xiuxius.embedrock;

import org.jetbrains.annotations.NotNull;

public interface EmbedrockConfigurationKeyword {

    @NotNull
    String getKeyword();

    @NotNull
    default String keyword() {
        return getKeyword();
    }
}
