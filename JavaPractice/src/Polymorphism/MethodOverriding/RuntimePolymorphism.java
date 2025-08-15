package Polymorphism.MethodOverriding;

class PolyParent{
    void test(){
        System.out.println("Parent class method");
    }
}

public class RuntimePolymorphism extends PolyParent{

    @Override
    void test() {
        System.out.println("Child class method");
    }

    public static void main(String[] args) {
        PolyParent pp = new PolyParent();
        pp.test();

        PolyParent polyParent = new RuntimePolymorphism(); //12 5  5 12
        polyParent.test();
    }
}

//Coding to interface
//Design principles and design patterns



