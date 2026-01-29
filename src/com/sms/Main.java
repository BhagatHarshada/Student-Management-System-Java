package com.sms;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        while(true){

            System.out.println("\n1.Add Student");
            System.out.println("2.View Students");
            System.out.println("3.Search Student");
            System.out.println("4.Sort Students");
            System.out.println("5.Remove Student");
            System.out.println("6.Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch(choice){

                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();

                    manager.addStudent(new Student(id, name, marks));
                    break;

                case 2:
                    manager.displayStudents();
                    break;

                case 3:
                    System.out.print("Enter ID to search: ");
                    manager.searchStudent(sc.nextInt());
                    break;

                case 4:
                    manager.sortStudents();
                    break;

                case 5:
                    System.out.print("Enter ID to remove: ");
                    manager.removeStudent(sc.nextInt());
                    break;

                case 6:
                    System.exit(0);
            }
        }
    }
}
