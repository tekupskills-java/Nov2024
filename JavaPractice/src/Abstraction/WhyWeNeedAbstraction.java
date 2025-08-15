package Abstraction;
//method declaration
//method implementation
abstract class Abstraction{
    abstract void eat(); //method declaration hiding implementation
}
class IndianWayOfEating extends Abstraction{
    @Override
    void eat() {//method implementation
        System.out.println("Indian people eats using there Hands");
    }
}

class WesternWayOfEating extends Abstraction{
    @Override
    void eat() {//method implementation
        System.out.println("Western people use Spoon and forks for eating");
    }
}

public class WhyWeNeedAbstraction {
}
