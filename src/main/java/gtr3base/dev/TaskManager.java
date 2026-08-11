package gtr3base.dev;

import gtr3base.dev.aop.Loggable;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class TaskManager {

    private final Task task;

    @Autowired
    public TaskManager(Task task) {
        this.task = task;
    }

    @PostConstruct
    public void postConstruct() {
        //System.out.println("TaskManager postConstruct");
    }

    @PreDestroy
    public void preDestroy() {
        //System.out.println("TaskManager preDestroy");
    }

    @Loggable(times = 3)
    public Integer printTask(){
        if(task == null){
            System.out.println("No current task");
            return 0;
        }else{
            System.out.println("Current task: " + task);
            //throw new RuntimeException("Exception in TM");
            return task.getDuration().intValue();
        }
    }
}
