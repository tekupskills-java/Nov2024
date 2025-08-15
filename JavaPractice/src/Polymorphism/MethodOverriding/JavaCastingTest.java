package Polymorphism.MethodOverriding;

class CastingParent{
    void test(){
        System.out.println("This is Parent class method ");
    }
}

public class JavaCastingTest extends CastingParent{

    public static void main(String[] args) {
        CastingParent pp = new CastingParent();  //no casting

        /*CastingParent cc = new JavaCastingTest(); //Upcasting
        cc.test();*/

        JavaCastingTest jj = (JavaCastingTest) new CastingParent(); //Down casting
        jj.test();
    }
}
