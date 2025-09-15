package com.example.demoForJpa.aspect;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    @Before("execution(* com.example.demoForJpa.service.StudentService.*(..))")
    public void logBeforeMethod() {
        System.out.println("Method before execution started");
    }

    @After("execution(* com.example.demoForJpa.service.StudentService.*(..))")
    public void logAfterMethod() {
        System.out.println("Method after execution completed");
    }
}
