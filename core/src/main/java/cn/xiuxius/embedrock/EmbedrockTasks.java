package cn.xiuxius.embedrock;


import lombok.Data;
import lombok.experimental.Accessors;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;


@Data
@Accessors(chain = true)
public class EmbedrockTasks {

    private final Map<String, EmbedrockTask> tasks = new HashMap<>();

    public EmbedrockTasks addTask(EmbedrockTask task) {
        tasks.put(task.getName(), task);
        return this;
    }

    public EmbedrockTask getTask(String name) {
        return tasks.get(name);
    }

    public EmbedrockTasks addTasks(Set<EmbedrockTask> tasks) {
        this.tasks.putAll(tasks.stream().collect(Collectors.toMap(EmbedrockTask::getName, task -> task)));
        return this;
    }

    public EmbedrockTasks setTasks(Set<EmbedrockTask> tasks) {
        this.tasks.clear();
        this.tasks.putAll(tasks.stream().collect(Collectors.toMap(EmbedrockTask::getName, task -> task)));
        return this;
    }

    public Set<EmbedrockTask> getTasks() {
        return new HashSet<>(tasks.values());
    }


}
