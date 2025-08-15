package ExceptionPrograms;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class ThrowThrowsIntro {

    public static void main(String[] args) throws FileNotFoundException {
        String fileName = "file does not exist";
        System.out.println("Message 2 "+fileName);

        File file = new File(fileName);
        FileInputStream stream = new FileInputStream(file); //Unhandled checked exception

        System.out.println("Will this message gets printed????");

    }

    void show()throws NullPointerException, ArithmeticException, FileNotFoundException{
        String fileName = "file does not exist";
        System.out.println("Message 2 "+fileName);
        if(fileName.length() > 1){
            throw new RuntimeException("This code will through runtime exception");
        }

        File file = new File(fileName);
        try {
            FileInputStream stream = new FileInputStream(file); //Unhandled checked exception
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

        System.out.println("Will this message gets printed????");
    }

}
