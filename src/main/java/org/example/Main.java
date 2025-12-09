package org.example;

import org.example.entities.Student;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello World!");

        Student stud1= new Student();
        stud1.gpa=4;
        stud1.fullname="Kamila Tanyrbergenova ";


        System.out.println(stud1.toString());

        Student stud2= new Student();
        Student stud3= new Student();

    }
}