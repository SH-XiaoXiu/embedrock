package cn.xiuxius.embedrock;

import lombok.Data;
import lombok.experimental.Accessors;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

@Data
@Accessors(chain = true)
public class ExecutorResults {

    private final Set<ExecutorResult> results = new HashSet<>();

    @NotNull
    public ExecutorResults addResult(@NotNull ExecutorResult result) {
        results.add(result);
        return this;
    }

    @NotNull
    public ExecutorResults addResults(@NotNull Collection<ExecutorResult> results) {
        this.results.addAll(results);
        return this;
    }

    @NotNull
    public ExecutorResults setResults(@NotNull Collection<ExecutorResult> results) {
        this.results.clear();
        this.results.addAll(results);
        return this;
    }

    @Nullable
    public ExecutorResult getSuccessResult() {
        return results.stream().filter(result -> result.getType() == ExecutorResultType.SUCCESS).findFirst().orElse(null);
    }

    @Nullable
    public ExecutorResult getFailureResult() {
        return results.stream().filter(result -> result.getType() == ExecutorResultType.FAILURE).findFirst().orElse(null);
    }

    @Nullable
    public ExecutorResult getWarningResult() {
        return results.stream().filter(result -> result.getType() == ExecutorResultType.WARNING).findFirst().orElse(null);
    }

    @Nullable
    public ExecutorResult getResult(ExecutorResultType type) {
        for (ExecutorResult result : results) {
            if (result.getType() == type) {
                return result;
            }
        }
        return null;
    }

}
