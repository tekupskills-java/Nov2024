package ExceptionPrograms;

public class RuntimeExceptionTest {

    public static void main(String[] args) {
       /* int a = 100 / 0;
        System.out.println("Result is "+a);  //*/

        int[] arr = new int[10];  // 0 - 9
        arr[20] = 1000;
        System.out.println(arr[20]);

        try {
            Class cls = Class.forName("RuntimeException");
        } catch (ClassNotFoundException e) {
            throw new java.lang.RuntimeException(e);
        }


    }
}


//logs   => .log file