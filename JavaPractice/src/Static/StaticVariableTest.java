package Static;

public class StaticVariableTest {
    static int age = 25;
    int salary =  50000;

    public static void main(String[] args) {
        StaticVariableTest obj1 = new StaticVariableTest();
        obj1.age = 30;
        obj1.salary = 70000;
        /*
        int local = 100;
        System.out.println(local);*/

        StaticVariableTest obj2 = new StaticVariableTest();
        obj2.age = 35;
        obj2.salary = 80000;

        System.out.println("value of static var for obj1 is "+obj1.age);//35
        System.out.println("value of static var for obj2 is "+obj2.age);//35

        StaticVariableTest obj3 = new StaticVariableTest();
    }
}

// SBH  =>    SBI
//10 Cr =>
//class Bank{
/*accountNumber;
age;
address;
balance;
bankName;   =>
IFSCCode;*/

//Utility classes
//Common methods which are used through out our application
//test()   => 40 classes
//

