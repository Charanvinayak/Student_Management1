package ReportCard_OOPS;

public class MainReport {
    public static void main(String[] args) {

        Student s1 = new Student("Charan",25,85);
        Student s2 = new Student("Kiran",25,91);
        Student s3 = new Student(s2.getName(),s2.getAge(),s2.getMarks());

        s3.setName("Charan(copy)");

        TopRankers tr = new TopRankers("Gokul",26,95,"Best Student");
        Teacher t = new Teacher("Rajesh",40,"Maths");

        System.out.println("***Teacher Details*** ");
        System.out.println();
        t.teach();
        t.teach("Algebra");
        System.out.println();

        System.out.println("***Showing everyone details***");
        System.out.println();
        Person[] p = { s1, s2 ,tr, t};

        for(Person obj : p){
            System.out.println(obj.getName()+" -> "+ obj.roles());
            obj.display();
            System.out.println();
        }

        System.out.println("Total Person : "+ Person.getTotalPerson());
    }
}
