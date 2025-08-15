package Polymorphism.MethodOverloading;

public class MethodOverloadingRule3 {
    //default
    void show(int a, String b){

    }

    //public
    private int show(String b, int a){
        return 100;
    }
}
