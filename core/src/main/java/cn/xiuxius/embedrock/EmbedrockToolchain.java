package cn.xiuxius.embedrock;


import lombok.Data;
import lombok.experimental.Accessors;

import java.nio.file.Path;

@Data
@Accessors(chain = true)
public class EmbedrockToolchain {

    private String name;
    private ExecutorType executorType;
    private Path path;
    private ExecutorIOType ioType;
    private ExecutorResults results;

}
