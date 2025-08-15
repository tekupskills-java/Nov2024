package Constructor;

public class ThisKeyWord {
    ThisKeyWord(){
        this("Java");
        System.out.println("No-arg constructor");
    }
    ThisKeyWord(String a){
        this(100, "Java Programs");
        System.out.println("String argument co  nstructor");
    }
    ThisKeyWord(int a){
        this();
        System.out.println("int arg constructor");
    }
    ThisKeyWord(int z, String mm){
        System.out.println("int and String arg constructor");
    }

    public static void main(String[] args) {
        ThisKeyWord tt = new ThisKeyWord(100);
    }
}
