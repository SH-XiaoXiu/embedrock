package cn.xiuxius.embedrock;


import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class EmbedrockVariable {
    private String name;
    private VariableType type;
    private String value;
    private boolean required;
    private String description;
}
