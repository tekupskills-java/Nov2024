package StringClass;

public class StringTest {

    public static void main(String[] args) {
        //equals() vs == operator

        String s1 = new String("Java11");
        String s2 = new String("Java");

        boolean t1 = s1.equals(s2);  //true
        System.out.println(t1);

        String s3 = "Java";
        String s4 = "Java";
        boolean t2 = s3.equals(s1);  //true
        System.out.println("value of t2 is "+t2);

    }
}
