package FlowControl;

public class NestedElseIfTest {

    public static void main(String[] args) {
        //marks > 90 %          => Merit
        //marks > 75% && < 90%  => Distinction
        //marks < 75% && >= 60% => First class
        //marks < 60% && >=35%  => Passed
        //marks < 35%           => Failed
        //Could not attend exam

        //months in year   12
        //days in a week   7


        int marks = 61;

        if(marks > 90){
            System.out.println("You are in Merit");
        } else if (marks >= 75 && marks <= 90) {
            System.out.println("You are in Distinction");
        } else if (marks < 75 && marks >= 60) {
            System.out.println("First class");
        } else if (marks > 35 && marks < 60) {
            System.out.println("Passed");
        } else{
            System.out.println("Failed ");
        }


        //else if    =>
        //else       =>


    }
}
