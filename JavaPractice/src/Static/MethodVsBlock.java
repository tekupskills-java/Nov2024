package Static;

//Hope for Best but prepare for the Worst
public class MethodVsBlock {
    static {
        System.out.println("This is static block");
    }
    static void test(){
        System.out.println("This is static method");
    }

    {
        System.out.println("This is instance block");
    }
    void dummy(){
        System.out.println("This is instance method");
    }
}
