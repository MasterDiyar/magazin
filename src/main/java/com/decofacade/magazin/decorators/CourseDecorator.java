package com.decofacade.magazin.decorators;

import com.decofacade.magazin.base.Course;

public abstract class CourseDecorator implements Course {
    protected Course wrappedCourse;

    public CourseDecorator(Course wrappedCourse) {
        this.wrappedCourse = wrappedCourse;
    }
    @Override
    public void getContent(){
        wrappedCourse.getContent();
    }

    @Override
    public String getDescription() {
        return wrappedCourse.getDescription();
    }
}
