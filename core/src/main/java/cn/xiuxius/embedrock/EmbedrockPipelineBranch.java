package cn.xiuxius.embedrock;


import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class EmbedrockPipelineBranch {

    private PipelineBranch branch;
    private EmbedrockPipeline pipeline;

}
