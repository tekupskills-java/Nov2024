package Java8;
//SOLID
//interface segregation

interface Normal{

    default void showww(){

    }

    static void ssss(){

    }
}

@FunctionalInterface
interface SAMInterfaceTest {
    void test();
   /* void show();
    void display();*/
}

public class SAMInterface {
}
