package gtr3base.dev;

import gtr3base.dev.aop.Loggable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class TaskExecutor {
    private Task task;

    @Autowired
    public TaskExecutor(Task task){
        this.task = task;
    }

    @Loggable(value = "ERROR", times = 10)
    public void executeTask(){
        System.out.printf("Executing task %s, it takes %s%n", task.getName(), task.getDuration());
    }
}

