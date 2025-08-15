package AccessModifier1;

import AccessModifier.DefaultAccessTest;
//import AccessModifier.DefaultParent;

class Car{
    void drive(){
        System.out.println("You can drive your car");
    }

    public static void main(String[] args) {
        Brake brake = new Brake();
        brake.applyBrake();
    }
}

class Nexon extends Car{

}

class Brake{
    void applyBrake(){
        System.out.println("Apply brakes");
    }
}



public class AccessModifier1Class {

    public static void main(String[] args) {
        DefaultAccessTest obj = new DefaultAccessTest();
        obj.test();

        /*DefaultParent def = new DefaultParent();
        def.display();*/

    }
}
