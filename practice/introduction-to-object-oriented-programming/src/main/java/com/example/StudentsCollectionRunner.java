package com.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class AscStudentComparator implements Comparator<StudentCollection> {
    @Override
    public int compare(StudentCollection student1, StudentCollection student2) {
        return Integer.compare(student1.getId(), student2.getId());
    }
}

class DescStudentComparator implements Comparator<StudentCollection> {
    @Override
    public int compare(StudentCollection student1, StudentCollection student2) {
        return Integer.compare(student2.getId(), student1.getId());
    }
}

public class StudentsCollectionRunner {
    public static void main(String[] args) {
        List<StudentCollection> students = List.of(new StudentCollection(1, "Ranga"),
                new StudentCollection(100, "Adam"),
                new StudentCollection(2, "Eve"));
        ArrayList<StudentCollection> studentsAl = new ArrayList<>(students);
        System.out.println(studentsAl);
        studentsAl.sort(new AscStudentComparator());
        System.out.println("Asc : " + studentsAl);
        studentsAl.sort(new DescStudentComparator());
        System.out.println("Desc : " + studentsAl);
        Collections.sort(studentsAl);
        System.out.println("Asc :" + studentsAl);
    }
}