package JavaBasicPrograms;

public class CreateVariablesAndCallThem {
    //datatype variableName = value;
    String name = "Java Programming";
    char cc = '@';
    int age = 990;

    public static void main(String[] args) {
        CreateVariablesAndCallThem obj  = new CreateVariablesAndCallThem();
        System.out.println("Value of variable name is "+obj.name);
        System.out.println("Value of variable age is "+obj.age);
    }

}
