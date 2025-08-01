package cn.xiuxius.embedrock;

import lombok.Data;
import lombok.experimental.Accessors;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Data
@Accessors(chain = true)
public class EmbedrockPipelineBranches {

    private final Map<PipelineBranch, EmbedrockPipelineBranch> branches = new HashMap<>();


    @NotNull
    public EmbedrockPipelineBranches addBranch(@NotNull EmbedrockPipelineBranch branch) {
        branches.put(branch.getBranch(), branch);
        return this;
    }

    @NotNull
    public EmbedrockPipelineBranches addBranches(@NotNull List<EmbedrockPipelineBranch> branches) {
        this.branches.putAll(branches.stream().collect(Collectors.toMap(EmbedrockPipelineBranch::getBranch, branch -> branch)));
        return this;
    }

    @NotNull
    public EmbedrockPipelineBranches setBranches(@NotNull List<EmbedrockPipelineBranch> branches) {
        this.branches.clear();
        this.branches.putAll(branches.stream().collect(Collectors.toMap(EmbedrockPipelineBranch::getBranch, branch -> branch)));
        return this;
    }

}
