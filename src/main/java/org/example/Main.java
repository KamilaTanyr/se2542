package org.example;

import org.example.entities.Student;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello World!");

        Student stud1= new Student();
        stud1.gpa=4;
        stud1.fullname="Kamila Tanyrbergenova ";

        //stud1.toString();
        System.out.println(stud1.toString());
    }
}