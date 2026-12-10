package com.example.demo.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Component
@Aspect // 관점 지향 프로그래밍을 위한 것
public class PrintExecutionTimeAspect
{
    @Around("@annotation(PrintExecutionTime)") // 감싸는 메서드
    public Object printExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable
    {
        long start = System.currentTimeMillis();
        var object = joinPoint.proceed();
        long executionTime = System.currentTimeMillis() - start;
        System.out.println("executed " + joinPoint.toShortString() + "with" +
                + joinPoint.getArgs().length +
                "args in " + executionTime + "ms.");
        return object;
    }
}
