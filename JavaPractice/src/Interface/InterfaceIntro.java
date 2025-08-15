package Interface;

//We use interface to achieve 100% abstraction   => this contains only abstract methods
//by default methods in interface are abstract.

//1 class can extends 1 classes
//1 class can implements multiple interfaces
//class Test extends Abcd, XYZ{
//}

//abstract class => non-abstract and abstract methods   =>
public interface InterfaceIntro {
     void test();
}

abstract class TestAb{

    void test1(){

    }
    abstract void test();
}

class TestInterface{

}
