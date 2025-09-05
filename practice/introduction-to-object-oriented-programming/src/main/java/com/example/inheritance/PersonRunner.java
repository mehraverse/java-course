package com.example.inheritance;

public class PersonRunner {
    public static void main(String[] args) {
        Employee employee = new Employee("Sam", "080999", "sample@test.com", "Manager", "XYZ");
        System.out.println(employee);
        System.out.println(employee.getEmail());
    }
}
