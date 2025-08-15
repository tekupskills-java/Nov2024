package AccessModifier1;

import AccessModifier.AMKTest;

public class AMKTestCheck extends AMKTest{

    public static void main(String[] args) {
        AMKTest amkTest = new AMKTest();
        amkTest.publicMethod();
        //amkTest.protectedMethod();

        AMKTestCheck amt = new AMKTestCheck();
        amt.protectedMethod();

    }
}
