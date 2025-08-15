package ExceptionPrograms;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class CompileTimeException {

    public static void main(String[] args) throws FileNotFoundException {

        //FileInputStream fileInputStream = new FileInputStream("ExceptionNotes.txt");
        /*System.out.println("Test message ");
        try {
            FileInputStream fileInputStream1 = new FileInputStream("ExceptionNotes.txt");
        } catch (FileNotFoundException e) {
            //throw new java.lang.RuntimeException(e);
            e.printStackTrace();
        }*/


        String fileName = "file does not exist";
        System.out.println("Message 2 "+fileName);

        File file = new File(fileName);
        try {
            FileInputStream stream = new FileInputStream(file); //Unhandled checked exception
        } catch (FileNotFoundException e) {
            throw new FileNotFoundException("We are not able to find the file with given name");
        }

        System.out.println("Test message ");  //
    }

}
