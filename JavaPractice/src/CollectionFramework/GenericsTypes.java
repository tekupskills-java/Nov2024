package CollectionFramework;

public class GenericsTypes<T> {

    private T t;

    public T get(){
        return this.t;
    }

    public void set(T t1){
        this.t=t1;
    }

    public static void main(String args[]){
        GenericsTypes<String> type = new GenericsTypes<>();
        type.set("Pankaj"); //valid

        GenericsTypes<Integer> type1 = new GenericsTypes<>(); //raw type
       // type1.set("Pankaj"); //invalid
        type1.set(10); //valid and autoboxing support

        GenericsTypes type2 = new GenericsTypes(); //raw type
        type2.set("Pankaj"); //valid
        type2.set(10); //valid and autoboxing support
    }

}
