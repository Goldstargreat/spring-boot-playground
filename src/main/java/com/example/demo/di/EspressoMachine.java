package com.example.demo.di;

import org.springframework.stereotype.Component;

@Component
public class EspressoMachine implements CoffeeMachine
{
    @Override
    public String brew()
    {
        return "Brewing coffee with Espresso Machine";
    }
}
