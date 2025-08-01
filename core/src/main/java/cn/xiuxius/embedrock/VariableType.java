package cn.xiuxius.embedrock;


import cn.xiuxius.embedrock.exception.EmbedrockIllegalArgumentException;
import lombok.Getter;
import org.jetbrains.annotations.NotNull;

@Getter
public enum VariableType implements EmbedrockConfigurationKeyword {
    PATH("PATH"),
    FILE("FILE"),
    DIR("DIR"),
    STRING("STRING"),
    NUMBER("NUMBER"),
    BOOLEAN("BOOLEAN"),
    ;

    private final String name;

    VariableType(String name) {
        this.name = name;
    }

    @Override
    public @NotNull String getKeyword() {
        return name;
    }

    public static VariableType fromName(@NotNull String name) {
        for (VariableType value : values()) {
            if (value.name.equalsIgnoreCase(name)) {
                return value;
            }
        }
        throw new EmbedrockIllegalArgumentException("Invalid embedrock variableType name: ", "name", name);
    }

}
