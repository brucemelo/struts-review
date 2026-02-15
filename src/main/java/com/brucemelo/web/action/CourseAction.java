package com.brucemelo.web.action;

import com.brucemelo.domain.Course;
import org.apache.struts2.ActionSupport;

import java.util.List;

public class CourseAction extends ActionSupport {
    private List<Course> courses;

    @Override
    public String execute() {
        courses = List.of(
                new Course(10, "Programacao Web"),
                new Course(20, "Arquitetura de Software"),
                new Course(30, "Banco de Dados")
        );
        return SUCCESS;
    }

    public List<Course> getCourses() {
        return courses;
    }
}
