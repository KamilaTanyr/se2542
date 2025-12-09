package org.example.entities;

public class Student {
    public Student(){
    }

    public String fullname;
    public int gpa;

    public String toString(){
        return "Student fullname - "+ this.fullname+ " gpa  = "+ this.gpa;
    }

}
