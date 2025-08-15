package ExceptionPrograms;

public class ExceptionHandlingEx {
    String name = "Java";
    void show(){
        System.out.println("Test message");
    }
    void display(){
        System.out.println("This line must execute");
    }

    public static void main(String[] args) {
        ExceptionHandlingEx ex = new ExceptionHandlingEx();
        ex.show();
       /* ex =  null;
        System.out.println("Value of name is "+ex.name); //NPE*/
        try {
            //The code which might cause an exception must go into try block
            ex =  null;
            System.out.println("Value of name is "+ex.name); //NPE
            System.out.println("will this get print? ");
            System.out.println("Value of name is "+ex.name); //NPE
        } catch (Exception exception){
            //we write logic for handling that exception
            System.out.println("You might have set obj reference to null which might be causing this issue ");

            //System.out.println("Whenever exception occurs in try block code inside catch block will executed ");
        }


        System.out.println("Check if this line will get printed");


/*        try{
            //The code which might cause an exception must go into try block
            ex.display();
        } catch (Exception exception){
            //we write logic for handling that exception
            System.out.println(exception.getCause());
        }*/
    }
}
