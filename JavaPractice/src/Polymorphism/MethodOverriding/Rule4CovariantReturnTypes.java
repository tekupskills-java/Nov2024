package Polymorphism.MethodOverriding;
//Whenever we need Parent class object we can send Child class object.
class Rule4{
    Rule4 returnSameClassObject(){
        Rule4 obj = new Rule4();
        return obj;
        //return new Rule4();
    }
    Rule4 test(int a){
        return new Rule4();
    }
}

public class Rule4CovariantReturnTypes extends Rule4{
    @Override
    Rule4 returnSameClassObject() {
        return new Rule4();
    }
   @Override
    Rule4CovariantReturnTypes test(int b) {
        return new Rule4CovariantReturnTypes();
    }

    public static void main(String[] args) {
        TestCovariant tt = new TestCovariant();
        Rule4 rr = new Rule4();
        Rule4CovariantReturnTypes child = new Rule4CovariantReturnTypes();
        tt.show(child);
    }
}

class TestCovariant {

    void show(Rule4 rule4){
        System.out.println("Method of TestCovariant");
    }

}

