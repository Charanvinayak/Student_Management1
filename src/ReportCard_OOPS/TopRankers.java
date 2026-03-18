package ReportCard_OOPS;

public class TopRankers extends Student {

    private String award ;

    TopRankers(String name, int age, int marks , String award){
        super(name, age, marks);
        this.award = award;
    }


    public String getAward() {
        return award;
    }

    public void setAward(String award) {
        this.award = award;
    }

    @Override
    String roles() {
        return "TopRankers";
    }

    @Override
    void display() {
        super.display();
        System.out.println("Award : " + award);
    }
}
