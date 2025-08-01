package cn.xiuxius.embedrock;

import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class PipelineCommand {

    private boolean isBuiltIn;

    private BuiltInCommand builtIn;

    private String original;

    private String commandHeader;

    private String commandBody;

}
