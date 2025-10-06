package com.decofacade.magazin;

import com.decofacade.magazin.base.*;
import com.decofacade.magazin.decorators.*;
import com.decofacade.magazin.facade.StudentPortalFacade;

public class DemoConcol {
    public static void main(String[] args) {
        StudentPortalFacade portal = new StudentPortalFacade();

        Course mathCourse = new MathCourse();
        mathCourse = new MentorSupportDecorator(new CertificateDecorator(mathCourse));

        Course programmingCourse = new GamificationDecorator(new ProgrammingCourse());

        portal.enrollInCourse(mathCourse);
        portal.enrollInCourse(programmingCourse);

        portal.startLearning(mathCourse);
        portal.completeCourse(mathCourse);

        portal.startLearning(programmingCourse);
        portal.completeCourse(programmingCourse);
    }
}
