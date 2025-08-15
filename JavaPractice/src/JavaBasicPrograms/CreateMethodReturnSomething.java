package JavaBasicPrograms;

public class CreateMethodReturnSomething {
    ///you can use any primitive data type as a returntype for a method if you don't want to use void as returntype.

    //Syntax 3
    //here this method will return something so do not use void return type
    //returntype methodName(){
    // your business logic will go inside these curly braces
    //}
    //=> When we don't use void as return type for a method then writing return statement in method is must.
    boolean testM(){

        return true;
    }

    int returnInt(){
        return  10000;
    }
    double methodReturnDouble(){
        return 1231232.87;
    }

    //Syntax 4
    //here this method will return something so do not use void return type
    //returntype methodName(parameter list /argument list){
    // your business logic will go inside these curly braces
    //}

    int add(int a, int b){
        return  a + b;
    }

    long multiply(long a, int b){
        long c = a * b;
        return c;
    }

}
