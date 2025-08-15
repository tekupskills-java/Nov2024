package Operators;

public class RelationOperator {
   /* ==, Equal to returns true if the left-hand side is equal to the right-hand side.
      !=, Not Equal to returns true if the left-hand side is not equal to the right-hand side.
      <, less than: returns true if the left-hand side is less than the right-hand side.
      <=, less than or equal to returns true if the left-hand side is less than or equal to the right-hand side.
      >, Greater than: returns true if the left-hand side is greater than the right-hand side.
      >=, Greater than or equal to returns true if the left-hand side is greater than or equal to the right-hand side.
*/
    public static void main(String[] args) {
        int a = 10;
        int b = 10;

        boolean t6 = (a >= b);
        System.out.println("t6 "+t6);  //

        boolean t5 = (a > b);
        System.out.println("t5 "+t5);  //

        boolean t4 = (a <= b);
        System.out.println("t4 "+t4 );  //

        boolean t3 = (a < b);
        System.out.println("t3 "+t3 );  //

        boolean t1 = (a == b);
        System.out.println(t1);


        boolean t2 = (a != b);
        System.out.println(t2);

    }
}
