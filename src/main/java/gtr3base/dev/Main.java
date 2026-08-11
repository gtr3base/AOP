package gtr3base.dev;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context
                = new AnnotationConfigApplicationContext("gtr3base.dev");

        /*Task task1 = context.getBean(Task.class);
        Task task2 = context.getBean(Task.class);

        System.out.println(task1 == task2);*/

        TaskManager manager = (TaskManager) context.getBean("taskManager");
        var result = manager.printTask();

        System.out.println(result);

        TaskExecutor executor = (TaskExecutor) context.getBean("taskExecutor");
        executor.executeTask();

        /*var props = context.getBean(TaskProperties.class);
        System.out.println(props);*/

        context.close();
    }
}