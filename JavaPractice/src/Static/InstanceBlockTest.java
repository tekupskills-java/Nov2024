package Static;

public class InstanceBlockTest {
    public InstanceBlockTest(){
        System.out.println("Constructor gets called as soon as we create an object");
    }

    {
        System.out.println("Instance block");
    }

    static {
        System.out.println("static block");
    }

    public static void main(String[] args) {
        System.out.println("In main method");
        InstanceBlockTest obj = new InstanceBlockTest();
        InstanceBlockTest obj1 = new InstanceBlockTest();
        //explain in how many different ways we create objects in Java?
    }
}
