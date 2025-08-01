package cn.xiuxius.embedrock;


import lombok.Getter;
import org.jetbrains.annotations.NotNull;

@Getter
public enum ExecutorType implements EmbedrockConfigurationKeyword {

    EXE("exe"),
    BAT("bat"),
    JAVA("jar"),
    PYTHON("py"),
    SH("sh"),
    UNKNOWN("unknown");

    private final String name;

    ExecutorType(String name) {
        this.name = name;
    }

    @Override
    public @NotNull String getKeyword() {
        return name;
    }

    public static ExecutorType fromName(@NotNull String name) {
        for (ExecutorType value : values()) {
            if (value.name.equalsIgnoreCase(name)) {
                return value;
            }
        }
        return UNKNOWN;
    }

}
