package Abstraction;
/*
4) If one abstract class extends another abstract class.
then it's not mandatory for that child class to provide
method implementations of abstract methods of super class.*/

abstract class AbstractClass1{
    abstract void test();
}
abstract class AbstractClass2 extends AbstractClass1{
    @Override
    void test() {
        System.out.println("Implementing Parent class's abstract method" +
                " in abstract child class");
    }

}

public class AbstractionRule4 {
}
