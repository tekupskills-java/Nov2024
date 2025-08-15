package ExceptionPrograms;

public class ThrowsExample {
    //Exception stack trace
    //trace
    //method call stack
    //main()  => throwsException() => display()  => add()
    void throwsException(ThrowsExample obj){
        obj.display(obj);  //NPE
        System.out.println("throwsException message ");
    }

    public static void main(String[] args) {
        ThrowsExample obb = new ThrowsExample();
        obb.throwsException(obb);
        System.out.println("in main method");
    }

    void display(ThrowsExample obj){
        obj.add();
        System.out.println("display test message ");
    }

    void add(){
        System.out.println("Add method");
    }
}
