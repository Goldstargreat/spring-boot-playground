package com.example.demo.aop;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

    @Target(ElementType.METHOD) // 메서드에만 붙일 수 있다
    @Retention(RetentionPolicy.RUNTIME) // 앱이 실행되는 동안에도 남아있음
    public @interface PrintExecutionTime //
    {

    }

    // 스티커(어노테이션) 만들기

