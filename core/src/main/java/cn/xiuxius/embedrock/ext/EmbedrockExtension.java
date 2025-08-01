package cn.xiuxius.embedrock.ext;

import cn.xiuxius.embedrock.EmbedrockConfigurationKeyword;
import cn.xiuxius.embedrock.exception.EmbedrockIllegalArgumentException;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;

@Getter
public enum EmbedrockExtension implements EmbedrockConfigurationKeyword {
    CLION("CLion");
    private final String name;

    EmbedrockExtension(String name) {
        this.name = name;
    }

    @Override
    public @NotNull String getKeyword() {
        return this.name;
    }

    /**
     * 通过名称获取EmbedrockExtension
     * @param name 扩展名称
     * @return EmbedrockExtension
     * @throws EmbedrockIllegalArgumentException 如果名称无效则抛出此异常
     */
    @NotNull
    public static EmbedrockExtension fromName(@NotNull String name) {
        for (EmbedrockExtension value : values()) {
            if (value.name.equalsIgnoreCase(name)) {
                return value;
            }
        }
        throw new EmbedrockIllegalArgumentException("Invalid embedrock extension name: ", "name", name);
    }

}
