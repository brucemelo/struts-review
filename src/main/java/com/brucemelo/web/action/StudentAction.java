package com.brucemelo.web.action;

import com.brucemelo.domain.Student;
import org.apache.struts2.ActionSupport;

import java.util.List;

public class StudentAction extends ActionSupport {
    private List<Student> students;

    @Override
    public String execute() {
        students = List.of(
                new Student(1, "Ana Torres"),
                new Student(2, "Bruno Lima"),
                new Student(3, "Carla Souza")
        );
        return SUCCESS;
    }

    public List<Student> getStudents() {
        return students;
    }
}
