package Polymorphism.MethodOverriding;

class Rule5Parent{
     void test(int a, int b, String n){

    }
}

class Rule5Child extends Rule5Parent{

    @Override
     void test(int a, int b, String n) {
        System.out.println("Test child class");
    }
}

class Rule5ChildsChild extends Rule5Child{
    @Override
    final void test(int a, int b, String n) {
        System.out.println("Test child class");
    }
}

public class MethodOverridingRule5 {
}
