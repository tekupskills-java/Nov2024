package StringClass;

public class MutableString {
    public static void main(String[] args) {
        String s1 = new String("Java");
        String s2 = new String("Java");
        boolean r1 = (s1.equals(s2));  //
        System.out.println(r1); //true

        StringBuffer s3 = new StringBuffer("Java");
        StringBuffer s4 = new StringBuffer("Java");
        boolean r2 = (s3.equals(s4));
        System.out.println(r2); //false
    }
    
}
