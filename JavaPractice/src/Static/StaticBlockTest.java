package Static;

public class StaticBlockTest {

    static {
        System.out.println("static block will executed as soon class gets loaded into " +
                " memory");
    }
    static int returnFromStatic(){
        System.out.println("Will this static method  get executed before main()?");
        return 100;
    }
    void test(){
        System.out.println("Will this method  get executed before main()?");
    }

    public static void main(String[] args) {
        /*System.out.println("Execution starts from main method");
        returnFromStatic();*/
        for(int i = 0; i < 1000000; i++){
            //900000 no active reference(we are not using these objects)  => GC will remove these objects from memory
            //100000 active reference(we are using these objects)
            StaticBlockTest object = new StaticBlockTest();  //
            object.test();
        }
        //Spring Boot program  => continue running  => stop or restart
    }
}
