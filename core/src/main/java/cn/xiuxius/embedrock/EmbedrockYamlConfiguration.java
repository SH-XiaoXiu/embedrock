package cn.xiuxius.embedrock;

import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class EmbedrockYamlConfiguration implements EmbedrockConfiguration{
    private GeneralDescription generalDescription;
    private EmbedrockVariables variables;
    private EmbedrockToolchains toolchains;
    private EmbedrockTasks tasks;
}
