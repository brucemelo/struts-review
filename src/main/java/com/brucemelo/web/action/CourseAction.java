package com.brucemelo.web.action;

import com.brucemelo.domain.Course;
import org.apache.struts2.ActionSupport;

import java.util.ArrayList;
import java.util.List;

public class CourseAction extends ActionSupport {
    private static final List<Course> courses = new ArrayList<>(List.of(
            new Course(10, "Web Programming1"),
            new Course(20, "Software Architecture"),
            new Course(30, "Databases")
    ));
    private Integer id;
    private String title;

    @Override
    public String execute() {
        if (title != null && !title.isBlank()) {
            long nextId = id != null ? id : courses.stream().mapToLong(Course::getId).max().orElse(0L) + 10;
            courses.add(new Course(nextId, title.trim()));
        }
        return SUCCESS;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
