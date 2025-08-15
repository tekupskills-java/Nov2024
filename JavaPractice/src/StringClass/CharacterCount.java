package StringClass;

public class CharacterCount {

    public static void main(String[] args) {
        String input = "JAVASAPROGRAM";
        // Character A is present 4 time
        // P
        printCharCount('A', input);
        //count of each character
        //J = 1
        //A = 4
        //V = 1
    }

    private static void printCharCount(char a, String input){
        char[] charArray = input.toCharArray();
        //counter => to calculate occurrence of specific char
        //for loop
        //
        int counter = 0;
        for(int i = 0; i < charArray.length; i++){
            if(charArray[i] == a){
                counter++;
            }
            //System.out.println("Character " +a + " is present " + counter +" time");
        }

        System.out.println("Character " +a + " is present " + counter +" time");
    }
}
