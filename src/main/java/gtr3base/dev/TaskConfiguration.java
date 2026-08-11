/*
package gtr3base.dev;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Primary;

@Configuration
public class TaskConfiguration {

    @Bean("main-task")
    @Primary
    public Task task(@Lazy TaskManager manager) {
        return new Task(manager);
    }

    */
/*@Bean("not-main-task")
    public Task task2(){
        return new Task();
    }*//*


    @Bean
    public TaskManager taskManager(
            */
/*@Qualifier("not-main-task")*//*
 Task task) {
        return new TaskManager(task);
    }
}
*/
