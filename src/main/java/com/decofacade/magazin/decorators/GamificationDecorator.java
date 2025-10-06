package com.decofacade.magazin.decorators;

import com.decofacade.magazin.base.Course;

public class GamificationDecorator extends CourseDecorator {
    public GamificationDecorator(Course course) {
        super(course);
    }

    @Override
    public void getContent() {
        super.getContent();
        System.out.println("Gamification");
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " + Gamification";
    }
}