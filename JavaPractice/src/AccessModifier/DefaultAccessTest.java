package AccessModifier;

class DefaultParent{
    public void display(){
        System.out.println("public method inside default class");
    }

}

public class DefaultAccessTest {

    public void test(){
        System.out.println("this is public method of public class");
    }
}
