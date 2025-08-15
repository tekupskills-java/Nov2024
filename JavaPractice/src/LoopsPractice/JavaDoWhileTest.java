package LoopsPractice;

public class JavaDoWhileTest {
    public static void main(String[] args) {

        int a = 0;

        //for loop vs while loop
        //if else vs switch case

        do {
            //in do while the code inside do block will execute atleast once even if the condition in does not gets satisfies
            System.out.println("Value of a is "+ a);   // 0 to 10
            //a = 0
            a++;
            //a = 1
        } while (a <= 1 && a == 0);




        /*int b = 0;

        while( b >  11 ){
            //if above condition is not satisfied code inside while loop will never gets executed
            System.out.println("Value of b is " + b);   // 0 to 10
            b++;
        }*/
    }
}
