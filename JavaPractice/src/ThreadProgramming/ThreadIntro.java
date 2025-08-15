package ThreadProgramming;

public class ThreadIntro extends Thread{

    public static void main(String[] args) {
        ThreadIntro thread = new ThreadIntro();   //New
        thread.setName("Thread1");
        thread.start();   //Runnable  Case 1
        //thread.start();
        //thread.stop();  //Dead
        //thread.run();    //Case 2
    }

    @Override
    public void run() { //Running
        System.out.println("Thread is in Running state " + " with name "+Thread.currentThread().getName());

        try {
            Thread.sleep(5000);    //Blocked
        } catch (InterruptedException e) {
            System.out.println("In catch block");
        }

        System.out.println("Dummy message");

        show();
    }

    void show(){
        System.out.println("Calling this method from run() method");
    }
}


