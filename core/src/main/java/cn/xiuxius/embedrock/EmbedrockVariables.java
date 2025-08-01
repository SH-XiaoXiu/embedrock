package cn.xiuxius.embedrock;


import lombok.Data;
import lombok.experimental.Accessors;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Data
@Accessors(chain = true)
public class EmbedrockVariables {

    private final List<EmbedrockVariable> variables = new ArrayList<>();


    public EmbedrockVariables addVariable(@NotNull EmbedrockVariable variable) {
        variables.add(variable);
        return this;
    }

    @NotNull
    public EmbedrockVariables addVariables(@NotNull Collection<EmbedrockVariable> variables) {
        this.variables.addAll(variables);
        return this;
    }

    @NotNull
    public EmbedrockVariables setVariables(@NotNull Collection<EmbedrockVariable> variables) {
        this.variables.clear();
        this.variables.addAll(variables);
        return this;
    }


}
