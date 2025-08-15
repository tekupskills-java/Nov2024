package Constructor;

class ParentR{
    ParentR(){
        System.out.println("No-arg Constructor of class ParentR");
    }
}
public class SameClassConstructors extends ParentR{
    SameClassConstructors(){
        this("Java",100);
        System.out.println("No-arg Constructor");
    }
    SameClassConstructors(int a){
        System.out.println("1 argument Constructor");
    }
    SameClassConstructors(String a, int b){
        this(100);
        System.out.println("2 argument Constructor");
    }

    public static void main(String[] args) {
        SameClassConstructors obb = new SameClassConstructors();
    }


}
