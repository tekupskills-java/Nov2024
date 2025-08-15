package JavaBasicPrograms;

public class MethodCallingUsingObject {

    void show(){
        System.out.println("This is show method of a class MethodCallingUsingObject");
    }

    void test(){
        System.out.println("Test method of a class MethodCallingUsingObject");
    }

    public static void main(String[] args){
        MethodCallingUsingObject obj1 = new MethodCallingUsingObject();  //

        //Syntax for calling methods using object
        //objectReferenceName.mathodName();

        obj1.show();   ///we are calling method using object we created
        obj1.test();


        MethodCallingUsingObject obbbb =  new MethodCallingUsingObject();
        obbbb.test();


    }
}
