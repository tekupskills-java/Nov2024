package Polymorphism.MethodOverriding;
/*
1) In java, a method can only be Overridden in Subclass, not in same class. (It should be parent child relationship.)
2) The argument list/method signature should be exactly the same as that of the overridden/parent class method.*/

class MethodOverridingParent{
    void test(int a, String b){
        System.out.println("This is Parent class method ");
    }
}

class MethodOverridingChild extends MethodOverridingParent{

    @Override
    void test(int aaa, String mmmm){

    }
}


public class MethodOverridingRules1And2 {
}
