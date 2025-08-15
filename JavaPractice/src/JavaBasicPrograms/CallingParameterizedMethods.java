package JavaBasicPrograms;

public class CallingParameterizedMethods {

    void noArgMethod1(){
        System.out.println("This method does not take any parameters");
    }

    void methodTaking2Params(int a, boolean b1){
        System.out.println("This method takes 2  parameters");
    }

    void test(long l){

    }

    void futureee(boolean bb, boolean cc, int kk){
        System.out.println("passing multiple parameters");
    }
    void dummy(double dd){

    }

    public static void main(String[] args) {
        CallingParameterizedMethods kkk = new CallingParameterizedMethods();
        kkk.noArgMethod1();
        kkk.test(2312323);
        kkk.methodTaking2Params(100,false);
        kkk.dummy(1231232.999);
        kkk.futureee(true,false,100);
    }
}
