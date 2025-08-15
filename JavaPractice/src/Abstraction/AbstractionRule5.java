package Abstraction;
/*
5) If concrete/non-abstract class extends  abstract class.
then its  mandatory for that child class to
provide method implementations of abstract methods of super class.*/

abstract class AbstractParent{
    abstract void show();
}
public class AbstractionRule5 extends AbstractParent{
    @Override
    void show() {
        System.out.println("Implementing abstract parent class's abstract method " +
                " in non-abstract child class");
    }

}
