package Inheritance;

//Access Modifiers
class Parent1{
    int age = 100;
    String name = "JavaProgram";
    void methodOfParent1(){
        System.out.println("This method belongs to class Parent1");
    }
    void test(){
        System.out.println("Test method of Parent1 class");
    }
}

class Child extends Parent1{
    public static void main(String[] args) {
        Child child = new Child();
        System.out.println("Accesing variable of Parent1 class "+child.name);
        child.methodOfParent1();
    }
}

//child class extends parent class
//Inheritance   =>
public class InheritanceIntro extends Parent1{

    public static void main(String[] args) {
        InheritanceIntro obj = new InheritanceIntro();
        System.out.println("Accessing variable of  Parent1 class "+obj.age);
        obj.methodOfParent1();
        obj.test();
       /* obj.methodOfParent1();
        obj.test();*/
    }
}


