package Java8;

@FunctionalInterface
interface DefaultMethodInterface {

    void test();

    default void display(){
        System.out.println("This is default method in interface");
    }

    default int intMethod(){
        return  100;
    }

    static void staticMethod(){
        System.out.println("This is static method in interface");
    }
}

public class DefaultVsStaticMethods implements DefaultMethodInterface{
    public static void main(String[] args) {

    }

    @Override
    public void test() {

    }

    @Override
    public void display() {
        System.out.println("This is DefaultVsStaticMethods class method ");
    }

    @Override
    public int intMethod() {
        return DefaultMethodInterface.super.intMethod();
    }
}
