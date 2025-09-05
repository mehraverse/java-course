package com.example.inheritance;

public class Employee extends Person {
    private String title;
    private String employer;

    public Employee(String name, String phone, String email, String title, String employer) {
        super(name);
        this.title = title;
        this.employer = employer;
    }

    @Override
    public String toString() {
        return "Employee [title=" + title + ", employer=" + employer + '\n' + super.toString() + "]";
    }

}
