package cn.xiuxius.embedrock;

import lombok.Data;
import lombok.experimental.Accessors;

import java.util.HashMap;
import java.util.Map;

@Data
@Accessors(chain = true)
public class EmbedrockToolchains {
    private final Map<String,EmbedrockToolchain> toolchains = new HashMap<>();
    public EmbedrockToolchains addToolchain(EmbedrockToolchain toolchain) {
        toolchains.put(toolchain.getName(),toolchain);
        return this;
    }
    public EmbedrockToolchain getToolchain(String name) {
        return toolchains.get(name);
    }



}
