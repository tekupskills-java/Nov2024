package ExceptionPrograms;

public class ExceptionHandl {
    void dummy(){
        System.out.println("Dummy method called ");
    }

    public static void main(String[] args) {
        ExceptionHandl obj = null;
        try{
            obj.dummy();     //NPE
            int a = 100/ 0; //Arithmetic Exception
        } catch (NullPointerException npe){
            npe.printStackTrace();
        } catch (Exception eee){
            eee.printStackTrace();
        }

        try {
            int a = 100/ 0; //Arithmetic Exception
        } catch (ArithmeticException ame){
            ame.printStackTrace();
        }

        System.out.println("Will this line get executed? ");
    }
}
