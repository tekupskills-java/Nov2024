package JavaBasicPrograms;

public class MethodCreationMoreSyntax {

    //Syntax 1
    //here this method will return nothing so use void return type
    //returntype methodName(){
    // your business logic will go inside these curly braces
    //}

    //access_modifier returntype methodName(){
    // your business logic will go inside these curly braces
    //}

    void show(){
        System.out.println("This is show method");
        return;
    }

    //Syntax 2
    //here this method will return nothing so use void return type
    //returntype methodName(parameter list /argument list){
    // your business logic will go inside these curly braces
    //}

    void test(long age){
        System.out.println("Printing parameter "+age);
    }

    void dummy(int a, boolean b, char c, double d){

    }


}
