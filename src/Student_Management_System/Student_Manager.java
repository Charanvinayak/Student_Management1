package Student_Management_System;

import java.util.ArrayList;

public class Student_Manager {

    private ArrayList<Student> students = new ArrayList<>();
    private int id = 1;

    public void addStudent( String name , int age , String course , double grade){
        Student student = new Student(id , name , age , course , grade);
        students.add(student);
        System.out.println("Student Added ID : " + id );
        id++;
    }

    public void showAllStudents(){
        if(students.isEmpty()){
            System.out.println("No Students is found");
            return;
        }
        for(Student s : students){
            s.display();
        }
    }

    public void searchById(int id){
        for(Student s : students){
            if(s.getId() == id){
                System.out.println("Student Found");
                s.display();
                return;
            }
        }
        System.out.println("Student Not Found with ID :"+id);
    }

    public void searchByName(String name){
        for(Student s : students){
            if(s.getName().equalsIgnoreCase(name)){
                System.out.println("Student Found");
                s.display();
                return;
            }
        }
        System.out.println("Student Not Found with Name :"+name);
    }

    public void updateStudent(int id , String name , int age , String course , double grade){
        for(Student s : students){
            if(s.getId() == id){
                s.setName(name);
                s.setAge(age);
                s.setCourse(course);
                s.setGrade(grade);
                System.out.println("Student Updated");
                s.display();
                return;
            }
        }
        System.out.println("Student Not Found with ID :"+id);
    }

    public void deleteStudent(int id){
        for(int i = 0; i < students.size(); i++) {
            if(students.get(i).getId() == id){
                students.remove(i);
                System.out.println("Student Deleted");
                return;
            }
        }
        System.out.println("Student Not Found with ID :"+id);
    }

    public void showCount(){
        System.out.println("Total Students : "+students.size());
    }


}
