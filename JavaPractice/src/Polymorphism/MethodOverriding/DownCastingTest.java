package Polymorphism.MethodOverriding;

class DownCastingParent{

    void test(){
        System.out.println("Parent class method");
    }

    void show(){
        System.out.println("Show method of Parent class");
    }
}
public class DownCastingTest extends DownCastingParent{
    @Override
    void show() {
        System.out.println("Child class show method");
    }

    void addition(){
        System.out.println("Method present in child class only");
    }

    public static void main(String[] args) {
       /* DownCastingParent upcast = new DownCastingTest();
        upcast.show();
        upcast.test();*/
       // upcast.addition();

        DownCastingTest downcast =(DownCastingTest) new DownCastingParent();  //
        System.out.println("test line");
        downcast.addition();

    }

}
