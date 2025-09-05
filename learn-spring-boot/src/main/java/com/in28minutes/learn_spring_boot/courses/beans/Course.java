package com.in28minutes.learn_spring_boot.courses.beans;

public class Course {
    private int id;
    private String name;
    private String author;

    public Course(int i, String string, String string2) {
        this.id = i;
        this.name = string;
        this.author = string2;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getAuthor() {
        return author;
    }

    @Override
    public String toString() {
        return "Course [id=" + id + ", name=" + name + ", author=" + author + "]";
    }
}
