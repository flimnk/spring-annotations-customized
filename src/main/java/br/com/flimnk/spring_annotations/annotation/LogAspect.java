package br.com.flimnk.spring_annotations.annotation;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LogAspect {
    @Around("@annotation(Log)")
    public Object automaticLog(ProceedingJoinPoint pj) throws Throwable {
        System.out.println("Before the method is called " + pj.getSignature());
        Object[] args = pj.getArgs();
        System.out.println("Received parameters:");

        for (Object arg : args) {
            System.out.println(" - " + arg);
        }

        Object result = pj.proceed();
        System.out.println("After the method is called " + pj.getSignature());
        return result;
    }

}