package cn.xiuxius.embedrock.cli;

import cn.xiuxius.embedrock.exception.EmbedrockIllegalEnvException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.nio.file.Path;

public interface EbrockValidator {
    /**
     * validate ebrock env interface
     * @param workingDir working dir
     * @param jarFileHome jar file home
     * @return validate result if validate success, return null
     */
    @Nullable
    EmbedrockIllegalEnvException validate(@NotNull Path workingDir, @NotNull Path jarFileHome);
}
