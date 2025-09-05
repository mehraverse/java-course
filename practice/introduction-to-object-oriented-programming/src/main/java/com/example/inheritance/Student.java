package com.example.inheritance;

public class Student extends Person {
    private String college;
    private int year;

    public Student(String name, String phone, String email, String college, int year) {
        super(name);
        this.college = college;
        this.year = year;
    }

    public String getCollege() {
        return college;
    }

    public void setCollege(String college) {
        this.college = college;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    @Override
    public String toString() {
        return "Student [college=" + college + ", year=" + year + "]";
    }
}
