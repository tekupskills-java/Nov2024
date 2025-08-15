package MemoryManagement;

public class HeapOutOfMemory {
    //Maven
    //Git
    void test(){
        HeapOutOfMemory oo = new HeapOutOfMemory();   //How Java reference
        oo =  new HeapOutOfMemory();
        show();
    }

    void show(){
        int a = 100;  //
    }

    public static void main(String[] args) {
        HeapOutOfMemory oo111 = new HeapOutOfMemory();  //
        oo111.test();
    }
    //main() => test() => show()   => method call stack
}
