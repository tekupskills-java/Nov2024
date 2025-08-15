package ExceptionPrograms;

public class CustomUnCheckedException extends RuntimeException{
    public CustomUnCheckedException(String msg){
        super(msg);
    }

    public CustomUnCheckedException(String msg, Throwable throwable){
        super(msg, throwable);
    }

}


class HandleCustomException{

    void display(String name){
        if(name.length() < 5){
            throw new CustomUnCheckedException("Please enter name with length greater than 5");
        }
        System.out.println("Inside display method");
    }

    public static void main(String[] args) {
        HandleCustomException obj = new HandleCustomException();
        obj.display("Test");
    }
}