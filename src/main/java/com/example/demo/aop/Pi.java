package com.example.demo.aop;

import org.springframework.stereotype.Component;

@Component // 스프링이 이 객체를 만들어서 관리함
public class Pi
{
    @PrintExecutionTime // 이 메서드는 시간을 측정하세요
    double calculate(int points)
    {
        int circle = 0;
        for(long i = 0; i < points; i++)
        {
            double x = Math.random() * 2 - 1;
            double y = Math.random() * 2 - 1;
            if(x * x + y * y <= 1)
            {
                circle++;
            }
        }
        return 4.0 * circle / points;
    }
}
