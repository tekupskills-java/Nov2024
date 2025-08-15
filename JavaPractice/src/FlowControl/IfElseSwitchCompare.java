package FlowControl;

public class IfElseSwitchCompare {
    public static void main(String[] args) {
        //spoon    => Maggie  Rice
        //regular spoon
        //fork

        int number = 37;
        String shirtSize = "";

        if(number == 28){
            System.out.println("Size of shirt is Extra Small");
        } else if (number == 30) {
            System.out.println("Size of shirt is Small");
        } else if (number == 32) {
            System.out.println("Size of shirt is Medium");
        } else if (number == 34) {
            System.out.println("Size of shirt is Large");
        } else if (number == 36) {
            System.out.println("Size of shirt is Extra Large");
        } else {
            System.out.println("Please provide correct number");
        }
    }
}
