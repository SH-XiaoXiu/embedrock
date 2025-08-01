package cn.xiuxius.embedrock;

import lombok.Data;
import lombok.experimental.Accessors;


@Data
@Accessors(chain = true)
public class EmbedrockExecStep {

    private String name;
    private int order;
    private EmbedrockPipeline pipeline;
    private EmbedrockPipelineBranches branches;

}
