package Constructor;
class Super{
    Super(){
        System.out.println("line number 4");
    }
    Super(String a){
        System.out.println("line number 7");
    }
}
public class SuperKeywordTest extends Super{
    SuperKeywordTest(){
        //super();  //JVM will add this line
        super("Java");
        System.out.println("line number 13");
    }

    public static void main(String[] args) {
        SuperKeywordTest tt = new SuperKeywordTest();
    }
}
