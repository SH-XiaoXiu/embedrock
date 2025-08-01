package cn.xiuxius.embedrock;

import cn.xiuxius.embedrock.exception.EmbedrockIllegalArgumentException;
import lombok.Getter;
import org.jetbrains.annotations.NotNull;

@Getter
public enum ExecutorIOType implements EmbedrockConfigurationKeyword {
    STDIO("stdio"),
    FILE("file");

    private final String name;

    ExecutorIOType(String name) {
        this.name = name;
    }


    public @NotNull String getKeyword() {
        return this.name;
    }

    public static ExecutorIOType fromName(@NotNull String name) {
        for (ExecutorIOType type : ExecutorIOType.values()) {
            if (type.name.equalsIgnoreCase(name)) {
                return type;
            }
        }
        throw new EmbedrockIllegalArgumentException("Invalid embedrock executorIOType name: ", "name", name);
    }


}
