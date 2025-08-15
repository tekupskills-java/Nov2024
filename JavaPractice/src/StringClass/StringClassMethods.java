package StringClass;

public class StringClassMethods {
    //indexOf()   =>
    //

    public static void main(String[] args) {

        String s = "ABCDEFGH";   //8
        int len =  s.length();
        System.out.println(len);  //8
        // A B C D E F G H
        // 0 1 2 3 4 5 6 7
       /* System.out.println("Index of G is "+s.indexOf("G"));   //6
        System.out.println("Index of D is "+s.indexOf("D"));   //3
        System.out.println("Character at index 7 is + "+s.charAt(2)); //C*/
        //String  => sequence of chars

        //for loop   init i = 0 cond i < s.length()  i++

        for(int i = 0; i  < s.length(); i++){
            System.out.println("Character at index "+ i + " is "+s.charAt(i));
        }

        // 1 2 3 4 5 6 7 8 9 10
        //
        System.out.println();


        int a = "A".compareTo("a");

        //ASCII table

        //H G F E D C B A
        // //for loop   init i = s.length()-1  cond i >= 0   i--
/*
        for(int i = s.length() - 1; i  >= 0; i--){
            System.out.println("Character at index "+ i + " is "+s.charAt(i));
        }
*/

        //print all the characters in given String
        //A
        //B
        //C
        //toCharArray();   will convert String into char array

        char[] charArray =  s.toCharArray();
        //
        for(int i = 0; i  < charArray.length; i++){
            System.out.println("Character at index  using Char array "+ i + " is "+charArray[i]);
        }

        String input = "Java"; //
        //avaJ
        //Calculator
        System.out.println("avaJ");
    }


}
