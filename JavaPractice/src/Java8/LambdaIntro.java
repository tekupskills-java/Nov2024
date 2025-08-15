package Java8;


interface LambdaTest{
    void test();
}

public class LambdaIntro implements LambdaTest{

    @Override
    public void test() {
        System.out.println("This is regular implementation");
    }

    public static void main(String[] args) {
        LambdaIntro lambdaIntro = new LambdaIntro();
        lambdaIntro.test();  //This is regular implementation

        LambdaTest testAnonymous = new LambdaTest() {
            @Override
            public void test() {
                System.out.println("This is anonymous implementation");
            }
        };

        testAnonymous.test();  //This is anonymous implementation


        LambdaTest lambdaTest = () -> {
            System.out.println("Implementing test method using Lambda expression");
        };

        lambdaTest.test();  //Implementing test method using Lambda expression
    }
}
