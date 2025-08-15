package Java8;

interface LambdaParams {
    void show(String name, int age);
    //void test();
}

interface AAAAAA{
    int addition(int a, int b, int c);
}

public class LambdaWithParameters {

    public static void main(String[] args) {

        AAAAAA aaaaaa = (int aa, int bb, int cc) -> {
            return  aa + bb + cc + 100;
        };

        int result  = aaaaaa.addition(10, 20, 30);
        System.out.println("Addition is "+result);   //

        LambdaParams lambdaParams = (String name11, int age) -> {
            System.out.println("Name is "+ name11 + " and age is "+age);
        };

        lambdaParams.show("Java", 35);

    }
}


