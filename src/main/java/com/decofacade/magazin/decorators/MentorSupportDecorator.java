package com.decofacade.magazin.decorators;

import com.decofacade.magazin.base.Course;

public class MentorSupportDecorator extends CourseDecorator {
    public MentorSupportDecorator(Course course) {
        super(course);
    }

    @Override
    public void getContent() {
        super.getContent();
        System.out.println("Personal mentor support activated.");
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " + Mentor Support";
    }
}
