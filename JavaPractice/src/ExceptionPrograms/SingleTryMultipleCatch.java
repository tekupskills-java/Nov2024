package ExceptionPrograms;


public class SingleTryMultipleCatch {
    void show(){
        System.out.println("Show method");
    }

    public static void main(String[] args) {
        try{
            int a = 100 / 10;
            System.out.println("Result is "+a);
            SingleTryMultipleCatch obj = new SingleTryMultipleCatch();
            obj.show();
            int[] arr = new int[5];
            arr[6] = 100;
        }  catch (NullPointerException npe){
            System.out.println("Inside null pointer exception catch block");
        } catch (ArithmeticException fe ){
            System.out.println("Inside Arithmetic exception catch block");
        }  catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException ){
            System.out.println("Inside ArrayIndexOutOfBoundsException exception catch block");
        } catch (RuntimeException ee){
            System.out.println("Inside  exception catch block");
        } catch (Exception ee2){
            System.out.println("Inside  exception catch block");
        }

        System.out.println("Final message");
    }
}
