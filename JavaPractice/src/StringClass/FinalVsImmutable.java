package StringClass;

public class FinalVsImmutable {

    public static void main(String[] args) {
        String s = "Java";
        s = " Programming";

        final String s2 =  "Java123";
        //s2 = "Program";

        String s3 = "Java123";

        FinalVsImmutable obj = new FinalVsImmutable();


        //reference s2 is final it means you can not use that reference again

        //in immutability Object itself becomes unmodifiable

    }
}
