package Constructor;

class A{
    A(){
        System.out.println("Class A Constructor");
    }
}
class B extends A{
    B(){
        System.out.println("Class B Constructor");
    }
    B(int a){
        System.out.println("Class B's Parameterized Constructor");
    }
}
public class ChainingTest extends B{
    ChainingTest(){
        System.out.println("Class ChainingTest Constructor");
    }
    public static void main(String[] args) {
        ChainingTest cc = new ChainingTest();
    }
}
