package com.brucemelo.web.action;

import com.brucemelo.domain.Course;
import org.apache.struts2.ActionSupport;

import java.util.ArrayList;
import java.util.List;

public class CourseAction extends ActionSupport {
    private static final List<Course> courses = new ArrayList<>(List.of(
            new Course(10, "Web Programming"),
            new Course(20, "Software Architecture"),
            new Course(30, "Databases")
    ));
    private Long id;
    private String title;

    @Override
    public String execute() {
        return SUCCESS;
    }

    public String add() {
        if (title != null && !title.isBlank()) {
            long nextId = (id != null) ? id : courses.stream().mapToLong(Course::getId).max().orElse(0L) + 10;
            courses.add(new Course(nextId, title.trim()));
        }
        return SUCCESS;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
}
