package Polymorphism.MethodOverriding;

//What is method hiding in Java?
class Rule6{
    static void test(int a){

    }

    void show(){

    }
}
public class Rule6Class extends Rule6{

    static void test(int a){

    }

    public static void main(String[] args) {
        Rule6Class child = new Rule6Class();
        child.show();
    }
}
