package ExceptionPrograms;

public class NullPointerExceptionTest {
    String name;  //
    void show(){
        System.out.println("Test message");
    }

    public static void main(String[] args) {
        NullPointerExceptionTest obj = new NullPointerExceptionTest();
        obj = null;
      //  System.gc();
        obj.show();

    }
}
