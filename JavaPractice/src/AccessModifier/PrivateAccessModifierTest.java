package AccessModifier;

//whatever private, you can not access it outside that class
class ParentAccess{
    private int age = 10;
    private void test(){
        System.out.println("This method is private");
    }
    public void testPublic(){
        System.out.println("This method is public");
    }

    public static void main(String[] args) {
        ParentAccess parent = new ParentAccess();
        parent.test();
    }
}

public class PrivateAccessModifierTest extends ParentAccess{

    public static void main(String[] args) {
        PrivateAccessModifierTest obj = new PrivateAccessModifierTest();
        //obj.test();
    }
}
