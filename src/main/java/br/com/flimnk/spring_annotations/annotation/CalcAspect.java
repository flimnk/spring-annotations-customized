package br.com.flimnk.spring_annotations.annotation;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

@Aspect
@Component
public class CalcAspect {

    @Before("@annotation(Calc)")
    public  void calcBefore(JoinPoint joinPoint){
        System.out.println("Checking values before calculation");
        var args = joinPoint.getArgs();
        Object divisor = String.valueOf(args[1]);
        if(divisor.equals("0"))  throw
                new ResponseStatusException
                        (HttpStatus.BAD_REQUEST, "Divisor value must be greater than 0");


    }


}