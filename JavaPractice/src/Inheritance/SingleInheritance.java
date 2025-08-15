package Inheritance;

class SingleParent {
    void singleParentMethod(){
        System.out.println("Single Inheritance parent");
    }
}
//SingleParent extends SingleInheritance
//
public class SingleInheritance extends SingleParent{

    public static void main(String[] args) {
        SingleInheritance oo = new SingleInheritance();
        oo.singleParentMethod();
    }
}
