package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CoffeeMaker
{
    private CoffeeMachine coffeeMachine;

    @Autowired
    public void setCoffeeMachine(CoffeeMachine coffeeMachine)
    {
        this.coffeeMachine = coffeeMachine;
    }

    public void makeCoffee()
    {
        System.out.println(coffeeMachine.brew());
    }
}
