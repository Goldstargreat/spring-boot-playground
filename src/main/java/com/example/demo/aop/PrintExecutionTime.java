package com.example.demo.aop;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

    @Target(ElementType.METHOD) // 이 어노테이션을 사용할 수 있는 대상이 메서드
    @Retention(RetentionPolicy.RUNTIME) //'실행 단계'에서 적용하는 어노테이션
    public @interface PrintExecutionTime // 이 클라스의 이름이 어노테이션으로 사용된다
    {

    }

