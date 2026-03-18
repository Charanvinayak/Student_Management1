package ReportCard_OOPS;

public final class Teacher extends Person {

    private String subject ;

    Teacher(String name, int age, String subject){
        super(name, age);
        this.subject = subject;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    @Override
    String roles() {
        return "Teacher";
    }

    @Override
    void display() {
        System.out.println("Name    : " + getName());
        System.out.println("Age     : " + getAge());
        System.out.println("Subject : " + subject);
    }

    public void teach(){
        System.out.println(getName() + " is teaching " + subject);
    }

    public void teach(String topic){
        System.out.println(getName() + " is teaching " + topic + " from " + subject + " subject");
    }



}
