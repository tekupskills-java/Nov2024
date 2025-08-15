package ThreadProgramming;

interface ABCD{
    void show();
}

public class AnonymousClassTest implements ABCD{

    @Override
    public void show() {
        System.out.println("Test impl");
    }

    public static void main(String[] args) {
        AnonymousClassTest obj = new AnonymousClassTest();
        obj.show();
    }
}

class ABCDAnonymous {

    public static void main(String[] args) {

        ABCD ab = new ABCD() {
            @Override
            public void show() {
                System.out.println("Implementation done using anonymous impl way");
            }
        };

        ab.show();
    }
}