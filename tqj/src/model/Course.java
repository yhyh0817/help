package model;

import java.io.Serializable;

public class Course implements Serializable {
    private String id;
    private String name;
    private int credits;
    private int hours;
    private String teacher;
    private String description;

    public Course() {
    }

    public Course(String id, String name, int credits, int hours, String teacher, String description) {
        this.id = id;
        this.name = name;
        this.credits = credits;
        this.hours = hours;
        this.teacher = teacher;
        this.description = description;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    public int getHours() {
        return hours;
    }

    public void setHours(int hours) {
        this.hours = hours;
    }

    public String getTeacher() {
        return teacher;
    }

    public void setTeacher(String teacher) {
        this.teacher = teacher;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "Course{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", credits=" + credits +
                ", hours=" + hours +
                ", teacher='" + teacher + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}
