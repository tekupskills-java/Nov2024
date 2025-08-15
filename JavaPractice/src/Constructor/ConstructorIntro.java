package Constructor;

public class ConstructorIntro {
    ConstructorIntro(){
        System.out.println("This is Constructor of a class");
    }
    void ConstructorIntro(){
        System.out.println("This is normal method of a class");
    }
    int add(int a, int b){
        System.out.println("Add method");
        return a+b;
    }
    public static void main(String[] args) {
        ConstructorIntro oo =  new ConstructorIntro();
        /*oo.add(10,20);
        oo.ConstructorIntro();*/
    }
}
