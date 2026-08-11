package gtr3base.dev;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("main-task")
//@Scope("prototype")
public class Task {
    private final String name;
    private final Long duration;

//    private TaskManager manager;

    public Task(/*TaskManager manager*/
        @Value("${task.name}") String name,
        @Value("${task.duration}") Integer duration
    ) {
//        this.manager = manager;
        this.name = name;
        this.duration = Long.valueOf(duration);
    }

    @PostConstruct
    public void postConstruct(){
        //System.out.println("task post construct");
    }

    @PreDestroy
    public void preDestroy(){
        //System.out.println("task pre destroy");
    }
    /*@Autowired
    public void setTaskManager(TaskManager manager) {
        this.manager = manager;
    }*/

    public String getName() {
        return name;
    }

    public Long getDuration() {
        return duration;
    }

    @Override
    public String toString() {
        return "Task{" +
                "name='" + name + '\'' +
                ", duration=" + duration +
                '}';
    }
}
