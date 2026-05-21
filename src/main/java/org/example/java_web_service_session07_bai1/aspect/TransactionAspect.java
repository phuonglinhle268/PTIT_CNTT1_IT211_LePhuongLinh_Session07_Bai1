package org.example.java_web_service_session07_bai1.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class TransactionAspect {

    @Around("execution(* org.example.java_web_service_session07_bai1.service.*.*(..))")
    public Object processTimingMethod(ProceedingJoinPoint joinPoint){
        String methodName = joinPoint.getSignature().getName();

        long startTime = System.currentTimeMillis();

        Object rs;
        try {
            rs = joinPoint.proceed();
        } catch (Throwable e){
            throw new RuntimeException(e);
        }
        long duaration = System.currentTimeMillis() - startTime;
        System.out.println(methodName + " thực thi "+duaration+ " ms");

        return rs;
    }
}