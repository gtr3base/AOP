package gtr3base.dev.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {

    /*@Before("execution(* gtr3base.dev.TaskManager.*(..))")
    public void logBefore(JoinPoint joinPoint) {
        System.out.println("Before method call: " + joinPoint.getSignature().getName());
    }

    @AfterReturning(
            value = "execution(* gtr3base.dev.TaskManager.*(..))",
            returning = "result")
    public void logAfterReturning(
            JoinPoint joinPoint,
            Object result
    ) {
        System.out.println("After returning method call: " + joinPoint.getSignature().getName() +
                " result: " + result);
    }

    @AfterThrowing(
            value = "execution(* gtr3base.dev.TaskManager.*(..))",
            throwing = "ex")
    public void logAfterThrowing(
            JoinPoint joinPoint,
            Exception ex
    ){
        System.out.println("After throwing method call: " + ex.getMessage());
    }

    @After("execution(* gtr3base.dev.TaskManager.*(..))")
    public void logAfter(JoinPoint joinPoint) {
        System.out.println("After method call: " + joinPoint.getSignature().getName());
    }*/

    /*@Around("execution(* gtr3base.dev.TaskManager.*(..))")
    public Object logAround(ProceedingJoinPoint pjp) throws Throwable {
        System.out.println("Before logAround");
        Object result = pjp.proceed();
        System.out.println("After logAround");
        return result;
    }*/

    @Before("@annotation(loggable)")
    public void log(JoinPoint joinPoint, Loggable loggable) {
        for(int i =0;i<loggable.times();i++){
            System.out.printf("LOG %s: before method:%s\n",loggable.value(),joinPoint.getSignature().getName());
        }
    }
}
