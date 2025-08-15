package ExceptionPrograms;

import java.io.Closeable;
import java.io.IOException;

public class CustomTryWithResource implements AutoCloseable {

    @Override
    public void close() throws IOException {
        System.out.println("Inside close method");
    }

    void show(){
        System.out.println("Inside show method ");
    }

    public static void main(String[] args) {

        try (CustomTryWithResource resource = new CustomTryWithResource()) {
            resource.show();
        } catch (IOException e) {
            System.out.println("Inside catch block");
            e.printStackTrace();
        }
    }
}
