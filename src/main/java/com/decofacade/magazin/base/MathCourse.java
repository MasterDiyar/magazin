package com.decofacade.magazin.base;

public class MathCourse implements Course{
    @Override
    public void getContent(){
        System.out.println("Math Course Content");
    }

    @Override
    public String getDescription(){
        return "Math Course";
    }
}
