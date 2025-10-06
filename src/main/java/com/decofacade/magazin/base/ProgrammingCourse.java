package com.decofacade.magazin.base;

public class ProgrammingCourse implements Course{
    @Override
    public void getContent() {
        System.out.println("Programming Course Content");
    }

    @Override
    public String getDescription() {
        return "Programming Course";
    }
}
