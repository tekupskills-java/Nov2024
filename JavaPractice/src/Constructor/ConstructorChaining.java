package Constructor;

class ConstructorParent{
    ConstructorParent(){
        System.out.println("No-arg constructor of ConstructorParent");
    }
}

public class ConstructorChaining extends ConstructorParent{
    ConstructorChaining(){
        System.out.println("No-arg constructor of ConstructorChaining");
    }

    ConstructorChaining(String a){
        //super(); //JVM will add this line for us
        System.out.println("Param constructor of ConstructorChaining");
    }

    public static void main(String[] args) {
        ConstructorChaining child =  new ConstructorChaining("Java");
    }
}
