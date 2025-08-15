package FlowControl;

public class BasicIfStatement {
    public static void main(String[] args) {
        int a = 20;
        int b = 20;

        //if value of b is greater than a, then print test message
        /*if( b >= a){
            System.out.println("Value of b is greater than a");
        }*/

        //condition for voting
        //age must be greater than 18 years
        int age = 27;
        if(age > 18){
            System.out.println("You can cast your vote ");
        } else {
            System.out.println("You can not cast your vote");
        }

    }
}
