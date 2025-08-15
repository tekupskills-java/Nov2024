package JavaBasicPrograms;

public class SimpleJavaMethodCalling {

    void show(long l, boolean b, double d){
        System.out.println("Show method ");
    }

    public static void main(String[] args) {
        SimpleJavaMethodCalling lkk = new SimpleJavaMethodCalling();  //we are creating Object of a class SimpleJavaMethodCalling
        lkk.show(123123232, true, 12123.000123);
    }
}


class AA{

    void show(int a, boolean bbb, long lo){
        System.out.println("This show method is taking 3 different arguments");
    }

    //Syntax for calling methods using object
    //objectReferenceName.mathodName();

    public static void main(String[] args){
        //ClassName referenceName = new ClassName();
        AA surya = new AA();
        surya.show(100, true, 989899898);


    }
}





