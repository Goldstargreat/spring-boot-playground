package com.example.demo.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Component
@Aspect // 관점 지향 프로그래밍을 위한 것
public class PrintExecutionTimeAspect
{
    @Around("@annotation(PrintExecutionTime)") // 스티커 붙은 메서드를 감싸서 실행하는 메서드
    public Object printExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable
    {
        long start = System.currentTimeMillis(); // 타이머 시작
        var object = joinPoint.proceed(); // 원래 메서드를 실행
        long executionTime = System.currentTimeMillis() - start; // 타이머 정지
        System.out.println("executed " + joinPoint.toShortString() + " with" +
                + joinPoint.getArgs().length +
                " args in " + executionTime + "ms."); // 결과 출력
        return object; // 계산 결과를 그대로 돌려줌
    }
}
