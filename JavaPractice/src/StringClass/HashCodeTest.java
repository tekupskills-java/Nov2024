package StringClass;

public class HashCodeTest {

    @Override
    public int hashCode() {
        return 10001;
    }

    public static void main(String[] args) throws CloneNotSupportedException {

        HashCodeTest t1 = new HashCodeTest();
        HashCodeTest t2 = new HashCodeTest();

        System.out.println("HashCode of t1 is "+t1.hashCode()); //10001
        System.out.println("HashCode of t2 is "+t2.hashCode()); //10001

        /*String s1 = new String("Java");  //Heap
        String s2 =  "Java";                    //SCP

        //
        System.out.println("HashCode of s1 is "+s1.hashCode());
        System.out.println("HashCode of s2 is "+s2.hashCode());*/



    }
}
