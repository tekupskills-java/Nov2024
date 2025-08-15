package Operators;

public class UnaryPlusPlusOperator {
    public static void main(String[] args) {
        int a = 10;
        System.out.println("Value of a is "+a);  //

        System.out.println("Value of a should be increased by 1  : "+ a++); //
        //Value is first used for computing the result and then incremented.
        System.out.println("Value of a after post increment is "+(a)); //

        int b = 20;
        System.out.println("Value of a should be increased by 1  : "+ (++b)); //
        //Value is incremented first, and then the result is computed.
        System.out.println("Value of a after pre increment is "+(b)); //


        System.out.println("value of b "+ b);
    }
}
