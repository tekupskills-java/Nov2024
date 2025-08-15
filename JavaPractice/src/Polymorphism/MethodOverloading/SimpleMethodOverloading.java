package Polymorphism.MethodOverloading;

public class SimpleMethodOverloading {
    //we will provide different inputs and then method will do addition operation
    //2 numbers
    //3 numbers
    //4 numbers
    //3 methods  =>
    //

    //method  =>
    //method name must be same

    void addition(){
        System.out.println("This method take no params");
    }

    void addition(int a, int b){
        int c = a+b;
        System.out.println("Addition of 2 numbers "+c);
    }

    void addition(int a, int b, int e){
        int c = a+b+e;
        System.out.println("Addition of 3 numbers "+c);
    }

    public void addition(int a, int b, int ff, int pp){
        int c = a+b+ff+pp;
        System.out.println("Addition of 4 numbers "+c);
    }

    public void addition(int a, int b, int ff, int pp, boolean n){
        int c = a+b+ff+pp;
        System.out.println("Addition of 4 numbers "+c);
    }

    /*public static void main(String[] args) {
        SimpleMethodOverloading obj = new SimpleMethodOverloading();
        obj.addition(100, 300, 4,5, true);
    }*/

    public static void main(int a){
        System.out.println("Overloaded version of main method");
    }
}
