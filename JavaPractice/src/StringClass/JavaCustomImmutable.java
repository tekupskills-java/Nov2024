package StringClass;

 final class Test{
    private final int id ;   //Mutable
    private final String name;  //Immutable
    Test(int id, String name){
        this.id = id;
        this.name = name;
    }

     public int getId() {
         return id;
     }

     public String getName() {
         return name;
     }

     @Override
     public String toString() {
         return "Test{" +
                 "id=" + id +
                 ", name='" + name + '\'' +
                 '}';
     } //it gives Object some meaningful representation
 }

public  class JavaCustomImmutable {

    public static void main(String[] args) {
        Test test = new Test(100, "Java");
        System.out.println(test.toString());

    }

}
