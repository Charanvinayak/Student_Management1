package Student_Management_System;

import java.util.Scanner;

public class MainClass {
    public static void main(String[] args) {
        Student_Manager sm = new Student_Manager();
        Scanner sc = new Scanner(System.in);

        sm.addStudent("Charan" , 25 , "BE" , 88);
        sm.addStudent("Raj" , 22 , "Agri" , 90);
        sm.addStudent("Goku",26,"Arts",90);

        boolean flag = true;

        while(flag){
            printScreen();
            System.out.println("Enter Your Choice : ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice){

                case 1:
                    System.out.print("Enter Name   : ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age    : ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Course : ");
                    String course = sc.nextLine();

                    System.out.print("Enter Grade  : ");
                    double grade = sc.nextDouble();
                    sc.nextLine();

                    sm.addStudent(name, age, course, grade);
                    break;

                case 2:
                    sm.showAllStudents();
                    break;

                case 3:
                    System.out.print("Enter Student ID: ");
                    int searchId = sc.nextInt();
                    sc.nextLine();
                    sm.searchById(searchId);
                    break;

                case 4:
                    System.out.print("Enter Student Name: ");
                    String searchName = sc.nextLine();
                    sm.searchByName(searchName);
                    break;

                case 5:
                    System.out.print("Enter Student ID to update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New Name   : ");
                    String newName = sc.nextLine();

                    System.out.print("New Age    : ");
                    int newAge = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New Course : ");
                    String newCourse = sc.nextLine();

                    System.out.print("New Grade  : ");
                    double newGrade = sc.nextDouble();
                    sc.nextLine();

                    sm.updateStudent(updateId, newName, newAge, newCourse, newGrade);
                    break;

                case 6:
                    System.out.print("Enter Student ID to delete: ");
                    int deleteId = sc.nextInt();
                    sc.nextLine();
                    sm.deleteStudent(deleteId);
                    break;

                case 7:
                    sm.showCount();
                    break;

                case 0:
                    System.out.println("Exiting system...");
                    flag = false;
                    break;

                default:
                    System.out.println(" Invalid choice. Please try again");

            }
        }


    }


    static void printScreen(){
        System.out.println("---------Choose Your Options----------");
        System.out.println("  1. Add Student");
        System.out.println("  2. View All Students");
        System.out.println("  3. Search by ID");
        System.out.println("  4. Search by Name");
        System.out.println("  5. Update Student");
        System.out.println("  6. Delete Student");
        System.out.println("  7. Total Count");
        System.out.println("  0. Exit");
    }
}

