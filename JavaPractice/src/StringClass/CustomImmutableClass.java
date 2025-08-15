package StringClass;

public final class CustomImmutableClass implements Cloneable{
    private String firstName;
    private String lastName;

    private HashCodeTest test;

    public static void main(String[] args) throws CloneNotSupportedException {
        CustomImmutableClass originalObj = new CustomImmutableClass();
        CustomImmutableClass clonedObj = (CustomImmutableClass) originalObj.clone();
        System.out.println(originalObj.hashCode());  //
        System.out.println(clonedObj.hashCode());   //
    }

}
