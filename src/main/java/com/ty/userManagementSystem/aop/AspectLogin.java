package com.ty.userManagementSystem.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class AspectLogin {

    @Before(value = "execution(* com.ty.userManagementSystem ..*(..))")
    public void logBefore(JoinPoint joinPoint){
        log.info("Entering into: "+joinPoint.getSignature().getName());
    }


    @AfterReturning(value = "execution(* com.ty.userManagementSystem ..*(..))",returning ="result")
    public void logAfter(JoinPoint joinPoint,Object result){
        log.info("Exiting from :"+joinPoint.getSignature().getName()+ " result :"+result);

    }
}
