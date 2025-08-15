package Static;

public class StaticVsInstanceBlock {
    {
        System.out.println("Instance block message test");
    }

    static {
        System.out.println("static block second");
    }

    static {
        System.out.println("static block");
    }

    {
        System.out.println("Instance block message Java");
    }

    public static void main(String[] args) {
        StaticVsInstanceBlock obj = new StaticVsInstanceBlock();

    }

    {
        System.out.println("Instance block message Program");
    }

}

class Testtt{
    void method1(){

    }
    void method2(){

    }
    void method3(){

    }

    public static void main(String[] args) {
        Testtt pp = new Testtt();
        pp.method3();
        pp.method1();
        pp.method2();
    }
}
