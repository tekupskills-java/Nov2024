package AccessModifier;

public class AMKTest {
    void defaultMethod(){
        System.out.println("Default access modifier method");
    }
    private void privateMethod(){
        System.out.println("Private access modifier method");
    }

    protected void protectedMethod(){
        System.out.println("Protected access modifier method");
    }

    public void publicMethod(){
        System.out.println("Public access modifier method");
    }
}


 class TTTTT{
    private int age = 100;

    void test(){
        int age;
        System.out.println("Age is ");

    }

     public static void main(String[] args) {
          int age = 10000;
     }

}



