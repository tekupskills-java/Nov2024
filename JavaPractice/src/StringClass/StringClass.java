package StringClass;

public class StringClass {

    public static void main(String[] args) {
        String s1 =  "123";
        String s2= "123123213.9999";
        String s3 = "true";
        String s4 = "888888888888000";
        String s5 = "1";

        String s = "Java";
        System.out.println("Print s before updating "+s); //Java
        s = s.concat(" Programming");
        System.out.println("Print s after updating "+s); //Java Programming

    }
}
