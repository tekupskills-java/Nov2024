package StringClass;

public class StringTestUsingOperator {

    public static void main(String[] args) {
        //==  operator => it will check memory address / reference

        String s1 = new String("Java");  //heap
        String s2 = new String("Java");  //

        boolean t1 = (s1 == s2);  //true  2 different
        System.out.println(t1);  //false

        String s3 = "Java";
        String s4 = "Java";   //scp
        boolean t2 = (s1 == s4);  //true    1
        System.out.println("value of t2 is "+t2);  //true
        //Methods of String class and there purpose. at least 10 methods we must know.

    }
}
