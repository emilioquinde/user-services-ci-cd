package com.cat.user_services.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class LoggingAspect {

    @Around("execution(* com.cat.user_services.service..*(..))")
    public Object logExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        String methodName = joinPoint.getSignature().toShortString();
        
        log.info("Starting execution of: {}", methodName);
        
        try {
            Object proceed = joinPoint.proceed();
            long executionTime = System.currentTimeMillis() - start;
            log.info("{} executed in {}ms", methodName, executionTime);
            return proceed;
        } catch (Throwable throwable) {
            log.error("Exception in {}: {}", methodName, throwable.getMessage());
            throw throwable;
        }
    }
}
