package cn.xiuxius.embedrock;


import lombok.Data;
import lombok.experimental.Accessors;


@Data
@Accessors(chain = true)
public class EmbedrockTask {

    private String name;
    private EmbedrockPipeline preAll;
    private EmbedrockPipeline preExec;
    private EmbedrockExecSteps postExecs;
    private EmbedrockPipeline afterExec;
    private EmbedrockPipeline afterAll;

}
