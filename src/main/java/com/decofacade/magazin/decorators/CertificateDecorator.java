package com.decofacade.magazin.decorators;

import com.decofacade.magazin.base.Course;

public class CertificateDecorator extends CourseDecorator{
    public CertificateDecorator(Course course) {
        super(course);
    }
    @Override
    public void getContent(){
        super.getContent();
        System.out.println("Certificate get content");
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", Certificate";
    }
}
