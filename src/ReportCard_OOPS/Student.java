package ReportCard_OOPS;

public class Student extends Person{

    private int marks;

    public Student(String name, int age, int marks){
        super(name, age);
        this.marks = marks;
    }




    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }

    public final String getGrade(){

        if      (marks >= 90) return "A+";
        else if (marks >= 80) return "A";
        else if (marks >= 70) return "B";
        else if (marks >= 60) return "C";
        else                  return "F";

    }


    @Override
    String roles() {
        return "Student";
    }

    @Override
    void display() {
        System.out.println("Name  :"+getName());
        System.out.println("Age   : " + getAge());
        System.out.println("Marks : " + marks);
        System.out.println("Grade : " + getGrade());

    }



}
