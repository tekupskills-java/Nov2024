package Constructor;
class BB extends AA{
    BB(){
        System.out.println("BB class's no-arg constructor");
    }
}
class AA{
    AA(String a){
        System.out.println("AA class's arg constructor");
    }
    AA(){
        System.out.println("AA class's no-arg constructor");
    }
}
public class ConstructorChainingTest  extends BB{
    ConstructorChainingTest(int a){
        System.out.println("class ConstructorChainingTest arg constructor");
    }
    public static void main(String[] args) {
        ConstructorChainingTest tt = new ConstructorChainingTest(100);
    }
}
