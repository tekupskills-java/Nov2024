package ExceptionPrograms;

public class IntroToException {

    void divide(int a, int b){
        /*if(b != 0){
            int c = a / b;
            System.out.println("result is "+c);
        } else {
            System.out.println("Please provide valid inputs");
        }
        show();*/

        int c = a / b;
        System.out.println("result is "+c);
        show();
    }

    void show(){
        System.out.println("Test message");
    }

    public static void main(String[] args) {
        IntroToException exception = new IntroToException();
        exception.divide(100, 10);
    }
}
