package ReportCard_OOPS;

public abstract class Person {

    private String name ;

    private int age ;

    private static int totalPerson = 0 ;



    public Person(){
        this("Unknown",0);

    }

    public Person(String name, int age){
        this.name = name ;
        this.age = age ;
        totalPerson++ ;
    }

    public Person(Person others){
        this(others.name,others.age);
    }




    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public static int getTotalPerson(){
        return totalPerson;
    }

    abstract void display();
    abstract String roles();

}
