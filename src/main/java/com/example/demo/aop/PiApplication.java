package com.example.demo.aop;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

// @Component
public class PiApplication implements ApplicationRunner {
    @Autowired
    private Pi pi; // 스프링이 pi 객체를 넣어

    @Override
    public void run(ApplicationArguments args) throws Exception {
        System.out.println("PI with 10,000 points = " + pi.calculate(10000));
        System.out.println("PI with 100,000 points = " + pi.calculate(100000));
        System.out.println("PI with 1,000,000 points = " + pi.calculate(1000000));
        System.out.println("PI with 10,000,000 points = " + pi.calculate(10000000));
        System.out.println("PI with 100,000,000 points = " + pi.calculate(100000000));
    }
}

// 실행 버튼
