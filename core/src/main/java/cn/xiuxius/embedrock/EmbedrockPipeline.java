package cn.xiuxius.embedrock;


import lombok.Data;
import lombok.experimental.Accessors;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

@Data
@Accessors(chain = true)
public class EmbedrockPipeline {

    private List<PipelineCommand> commands = new ArrayList<>();

    @NotNull
    public EmbedrockPipeline addCommand(@NotNull PipelineCommand command) {
        this.commands.add(command);
        return this;
    }

    @NotNull
    public EmbedrockPipeline addCommand(@NotNull String command) {
        this.commands.add(new PipelineCommand().setOriginal(command));
        return this;
    }

    @NotNull
    public EmbedrockPipeline addCommands(@NotNull List<PipelineCommand> commands) {
        this.commands.addAll(commands);
        return this;
    }

}
