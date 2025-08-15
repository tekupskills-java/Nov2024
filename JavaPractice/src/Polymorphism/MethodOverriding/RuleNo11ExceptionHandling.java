package Polymorphism.MethodOverriding;

/*An overriding method can throw any unchecked exceptions, regardless of whether the overridden method
        throws exceptions or not.
However, the overriding method should not throw checked exceptions that are new or broader
than the ones declared by the overridden method.
The overriding method can throw narrower or fewer exceptions than the overridden method.*/

import java.io.FileNotFoundException;
import java.io.IOException;

class Rule11{

    String s = new String("Java"); //2 Heap SCP
    String s1 = "Java";  //equals()  String SB

    boolean t = (s == s1);  // false

    final int a = 100;  //
    //a = 1000;
    int b =  100;

    boolean tt = (a == b); //

     void show() throws NullPointerException {

     }
}
public class RuleNo11ExceptionHandling extends Rule11{

    @Override
    void show()throws RuntimeException {
        System.out.println("Child class method");
    }
}
