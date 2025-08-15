package ExceptionPrograms;

public class TryWithFinally {
    public static void main(String[] args) {
        try {
            int a = 100 / 0;
            System.out.println("Result is "+a);
        } catch (ArithmeticException ame){
            System.out.println("We got ArithmeticException ");
            ame.printStackTrace();
        } finally {
            System.out.println("This code will always gets executed whether try " +
                    " blocks causes any exception or not. ");
        }

        try{
            int bb = 100 /0;
            System.out.println("Test message ");
        } finally {
            System.out.println("Finally block");
        }


    }
}
