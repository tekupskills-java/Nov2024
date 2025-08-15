package Polymorphism.MethodOverriding;

class MMethodOvr1{
    void add(int a, int b){
        System.out.println("Addition of 2 numbers is "+(a+b));
    }
}

class MethodOvrChild1 extends MMethodOvr1{
    public static void main(String[] args) {
        MethodOvrChild1 child1 = new MethodOvrChild1();
        child1.add(10, 30);
    }
}

class MethodOvrChild2 extends MMethodOvr1{
    public static void main(String[] args) {
        MethodOvrChild2 child1 = new MethodOvrChild2();
        child1.add(25, 35);
    }
}

public class MethodOverridingIntro  extends MMethodOvr1{

    @Override
    void add(int a, int b) {
        System.out.println("Addition of 2 numbers is "+(a+b+40));
    }

    public static void main(String[] args) {
        MethodOverridingIntro child1 = new MethodOverridingIntro();
        child1.add(2, 3); //40   5 45
    }
}
