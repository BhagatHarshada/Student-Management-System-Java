package com.sms;

import java.util.*;

public class StudentManager {

    ArrayList<Student> studentList = new ArrayList<>();
    HashMap<Integer, Student> studentMap = new HashMap<>();
    Set<Integer> idSet = new HashSet<>();

    // Add student
    public void addStudent(Student s) {

        if(idSet.contains(s.id)){
            System.out.println("Duplicate ID not allowed!");
            return;
        }

        studentList.add(s);
        studentMap.put(s.id, s);
        idSet.add(s.id);

        System.out.println("Student Added Successfully!");
    }

    // Display students
    public void displayStudents() {
        for(Student s : studentList){
            System.out.println(s);
        }
    }

    // Search student
    public void searchStudent(int id){
        if(studentMap.containsKey(id)){
            System.out.println(studentMap.get(id));
        }else{
            System.out.println("Student not found!");
        }
    }

    // Sort students by marks
    public void sortStudents(){
        Collections.sort(studentList, new Comparator<Student>() {
            public int compare(Student s1, Student s2){
                return Double.compare(s2.marks, s1.marks); // descending
            }
        });

        System.out.println("Students sorted by marks!");
    }

    // Remove student
    public void removeStudent(int id){

        if(studentMap.containsKey(id)){

            Student s = studentMap.get(id);

            studentList.remove(s);
            studentMap.remove(id);
            idSet.remove(id);

            System.out.println("Student removed!");
        }else{
            System.out.println("Student not found!");
        }
    }
}
