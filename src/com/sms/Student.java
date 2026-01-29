package com.sms;

public class Student {
    int id;
    String name;
    double marks;

    // Constructor
    public Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    // toString method
    public String toString() {
        return id + " - " + name + " - " + marks;
    }
}
