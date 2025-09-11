package ThreadProgramming;
class Power {
      void printPower(int n) {//method is synchronized   //inconsistent
          synchronized (Power.class){ //acquires the lock on object
              int temp = 1;
              for (int i = 1; i <= 5; i++) {
                  System.out.println(Thread.currentThread().getName() + ":- " + n + "^" + i + " value: " + n * temp); //3 9 27 81 243  //2 4 8 16 32
                  temp = n * temp;
                  try {
                      Thread.sleep(500);
                  } catch (Exception e) {
                      System.out.println(e);
                  }
              }
          }
/*
          for(int i = 0; i < 3; i++){
              System.out.println(Thread.currentThread().getName() + ":- "+ i ); //3 9 27 81 243  //2 4 8 16 32
          }*/

    }
}
//join() method
class Thread1 extends Thread {
    Power p;
    Thread1(Power p) {
        this.p = p;
    }

    public void run() {
        p.printPower(2);
    }
}

class Thread2 extends Thread {
    Power p;
    Thread2(Power p) {
        this.p = p;
    }

    public void run() {
        p.printPower(3);
    }
}

public class SynchronizationTest {

    public static void main(String[] args) {
        Power obj = new Power();//only one object
        Thread1 p1 = new Thread1(obj);
        p1.setName("Thread1");
        Thread2 p2 = new Thread2(obj);
        p2.setName("Thread2");
        Thread3 p3 = new Thread3(obj);
        p3.setName("Thread3");
        p1.start();
        p2.start();
        p3.start();
    }

}


class Thread3 extends Thread {
    Power p;
    Thread3(Power p) {
        this.p = p;
    }

    Thread3(Power p, String name) {
        this.p = p;
    }

    public void run() {
        p.printPower(3);
    }
}



//Deadlock
//producer consumer
//wait() notify() and notifyAll()
//anonymous class implementation

//class implements 1 interface
//class implements 1 interface//class implements 1 interface
