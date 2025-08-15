package Polymorphism.MethodOverriding;
/*4) The access level cannot be more restrictive than the overridden method’s access level.
For example: if the super class method is declared public then the over-ridding method in the
sub-class cannot be either private or default or protected.*/

//private > default > protected > public
class Rule4Parent{
     void show(){
        System.out.println("This is Parent class's method ");
    }
}

class Rule4Child1 extends Rule4Parent{
    @Override
    void show() {
        System.out.println("This is Child class method ");
    }
}
public class MethodOverridingRUle4 {
}
