package JavaBasicPrograms;

import Polymorphism.MethodOverloading.SimpleMethodOverloading;

public class AAA {
    //we must load AAA.class into JVM then only we can execute code inside AAA class.
    //what will happen if JVM won't be able to find String.class?
    //We will get CLassNotFoundException or class loader error
    String ss = new String("Java");
    Integer i = 100;

    public static void main(String[] args) {
        System.out.println("AAA class executed");

        SimpleMethodOverloading aa = new SimpleMethodOverloading();
        aa.addition(10,20,30,40);
    }
}

