package StringClass;

public class StringCompareTo {

    public static void main(String[] args) {
        int a = "A".compareTo("a");   // a = 97   A = 65  65-97 = -32
        System.out.println(a);

        int b = "a".compareTo("A");   // a = 97 -  A = 65  97-65 = 32
        System.out.println(b);

        int c = "B".compareTo("B");   // 66 - 66 = 0
        System.out.println(c);
        //
    }
}
