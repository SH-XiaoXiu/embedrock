package cn.xiuxius.embedrock;


import lombok.Data;
import lombok.experimental.Accessors;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Map;

@Data
@Accessors(chain = true)
public class ExecutorResult {

    private ExecutorResultType type;
    private final Map<Integer, String> codes = new HashMap<>();

    @NotNull
    public ExecutorResult addCode(int code, @NotNull String message) {
        this.codes.put(code, message);
        return this;
    }

    @NotNull
    public ExecutorResult setCodes(@NotNull Map<Integer, String> codes) {
        this.codes.clear();
        this.codes.putAll(codes);
        return this;
    }

    @NotNull
    public ExecutorResult setType(@NotNull ExecutorResultType type) {
        this.type = type;
        return this;
    }


    @NotNull
    public String getMessage(int code) {
        return codes.get(code);
    }


}
