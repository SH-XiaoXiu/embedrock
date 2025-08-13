package cn.xiuxius.embedrock.cli;

import cn.xiuxius.embedrock.exception.EmbedrockIllegalArgumentException;
import lombok.Getter;
import org.jetbrains.annotations.NotNull;

@Getter
public enum EbrockEnvType {
    NONE("NONE"),
    APP_ENV_VAR("APP_ENV_VAR"),
    APP_CONFIG("APP_CONFIG"),
    PACK("PACK"),
    PROJ("PROJ"),
    WIZARD("WIZARD"),
    INIT("INIT");

    private final String name;

    EbrockEnvType(String name) {
        this.name = name;
    }

    public static EbrockEnvType fromName(@NotNull String name) {
        for (EbrockEnvType env : EbrockEnvType.values()) {
            if (env.name.equals(name)) {
                return env;
            }
        }
        throw new EmbedrockIllegalArgumentException("Invalid embedrock EbrockEnv name: ", "name", name);
    }

}
