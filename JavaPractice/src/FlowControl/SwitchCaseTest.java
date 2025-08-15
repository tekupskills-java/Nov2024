package FlowControl;

public class SwitchCaseTest {
    public static void main(String[] args) {
        //28  =  Extra Small
        //30 = Small
        //32 = Medium
        //34 = Large
        //36 = Extra Large

        int number = 30;
        String shirtSize = "";
        switch (number){
            case 28:
                shirtSize = "Extra Small";
                System.out.println("Size of shirt is "+shirtSize);
                break;
            case 30:
                shirtSize = "Small";
                System.out.println("Size of shirt is "+shirtSize);
                break;
            case 32:
                shirtSize = "Medium";
                System.out.println("Size of shirt is "+shirtSize);
                break;
            case 34:
                shirtSize = "Large";
                System.out.println("Size of shirt is "+shirtSize);
                break;
            case 36:
                shirtSize = "Extra Large";
                System.out.println("Size of shirt is "+shirtSize);
                break;
            default:
                shirtSize = "Please provide correct size";
                System.out.println("Please provide correct size");
        }

        System.out.println("Size of shirt is "+shirtSize);
    }
}
