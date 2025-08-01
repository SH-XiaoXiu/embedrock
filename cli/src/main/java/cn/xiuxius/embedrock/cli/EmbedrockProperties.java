package cn.xiuxius.embedrock.cli;

import lombok.Data;
import lombok.Getter;

import java.util.List;
import java.util.Map;

//@Configuration
//@ConfigurationProperties(prefix = "embedrock")
@Data
public class EmbedrockProperties {

    private General general;
    private List<Map<String, Variable>> variables;
    private Map<String, Toolchain> toolchains;
    private Map<String, Task> task;

    @Data
    public static class General {
        private String space;
        private String id;
        private String description;
        private String version;
        private String author;
        private String email;
        private String website;
        private List<String> supportExts;
    }

    @Data
    public static class Variable {
        private String type;
        private String value;
        private boolean required;
        private String description;
    }

    @Data
    public static class Toolchain {
        private Exec exec;
        private String out;
        private List<Integer> success;
        private List<Integer> warning;
    }

    @Data
    public static class Exec {
        private ExecType type;
        private String path;
    }

    @Getter
    public enum ExecType {
        EXE("exe"), BAT("bat"), JAVA("java"), PYTHON("python"), SH("sh"), UNKNOWN("unknown");

        private final String name;

        ExecType(String name) {
            this.name = name;
        }
    }

    @Data
    public static class Task {
        private List<String> preAll;
        private List<Object> preExec;
        private Map<String, PostExec> postExecs;
        private List<String> afterExec;
        private List<String> afterAll;
    }

    @Data
    public static class PostExec {
        private int order;
        private List<String> pipeline;
        private Last lastWarning;
        private Last lastFailure;
    }

    @Data
    public static class Last {
        private List<String> pipeline;
    }
}
