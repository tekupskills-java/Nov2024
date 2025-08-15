package Operators;

public class LogicalOperators {
          /* &&, Logical AND: returns true when both conditions are true.
            ||, Logical OR: returns true if at least one condition is true.
            !, Logical NOT: returns true when a condition is false and vice-versa*/

    public static void main(String[] args) {

        int a  = 10;
        int b  = 20;
        boolean t1 = ( a > 5 && b < 50);
        System.out.println("t1 "+ t1);

        boolean t2 = ( a > 5 && b >= 50);
        System.out.println("t2 "+ t2);

        boolean t3 = (a < 5 || b >= 50);
        System.out.println("t3 "+ t3);  //false

        boolean t4 = !(a < 5 || b >= 50);
        System.out.println("t4 "+ t4);  //true


        boolean t5 = !(a > 5 || b >= 50);
        System.out.println("t5 "+ t5);  //false

    }
}
