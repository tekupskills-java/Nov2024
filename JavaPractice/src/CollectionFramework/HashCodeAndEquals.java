package CollectionFramework;

/*
The basic rule of the contract states that if two objects are equal to each other based on equals() method,
then the hash code must be the same, but if the hash code is the same, then equals() can return false.
*/

public class HashCodeAndEquals {
    String name;

    HashCodeAndEquals(String name){
        this.name = name;
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override
    public int hashCode() {
        return 9099;
    }

    public static void main(String[] args) {
        HashCodeAndEquals has1 = new HashCodeAndEquals("Test");
        System.out.println("HashCode of has1 is "+has1.hashCode());
        HashCodeAndEquals has2 = new HashCodeAndEquals("Test");
        System.out.println("HashCode of has2 is "+has2.hashCode());
        boolean test =  has1.equals(has2);
        System.out.println(test);  //
    }
}
