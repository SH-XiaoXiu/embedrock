package cn.xiuxius.embedrock;

import lombok.Data;
import lombok.experimental.Accessors;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.*;
import java.util.stream.Collectors;

@Data
@Accessors(chain = true)
public class EmbedrockExecSteps {

    private final Map<String, EmbedrockExecStep> steps = new HashMap<>();

    @NotNull
    public List<EmbedrockExecStep> getSortedSteps() {
        return steps.values().stream().sorted(Comparator.comparingInt(EmbedrockExecStep::getOrder)).toList();
    }

    @Nullable
    public EmbedrockExecStep getStep(String name) {
        return steps.get(name);
    }


    @NotNull
    public EmbedrockExecStep addStep(@NotNull EmbedrockExecStep step) {
        steps.put(step.getName(), step);
        return step;
    }

    @NotNull
    public EmbedrockExecStep addStep(@NotNull String name, int order, @NotNull EmbedrockPipeline pipeline) {
        EmbedrockExecStep step = new EmbedrockExecStep();
        step.setName(name);
        step.setOrder(order);
        step.setPipeline(pipeline);
        steps.put(name, step);
        return step;
    }

    @NotNull
    public EmbedrockExecSteps addSteps(@NotNull List<EmbedrockExecStep> steps) {
        this.steps.putAll(steps.stream().collect(Collectors.toMap(EmbedrockExecStep::getName, step -> step)));
        return this;
    }

    @NotNull
    public EmbedrockExecSteps setSteps(@NotNull List<EmbedrockExecStep> steps) {
        this.steps.clear();
        this.steps.putAll(steps.stream().collect(Collectors.toMap(EmbedrockExecStep::getName, step -> step)));
        return this;
    }

}
