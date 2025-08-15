package Polymorphism.MethodOverriding;
/*Return type must be same for both parent and child class methods.
-> Primitive data types*/
class Rule3ParentPrimitive{
    long add(int a, int b){
        return a+b;
    }
}

public class MethodOverridingRule3Primitive extends Rule3ParentPrimitive{

    @Override
    long add(int a, int b) {
        return (a+b+100);
    }
}
