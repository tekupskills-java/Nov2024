package Inheritance;
class GrandFather{
    void grandFather(){         System.out.println("Grand Father class method");     }
}
class Father extends GrandFather{
    void father(){    System.out.println("Father class method");     }
}
class Children extends Father{
    void children(){         System.out.println("Grand Father class method");     }
}
class GrandChild extends Children{

}

public class MultiLevelInheritance extends GrandChild{
}
