import java.lang.reflect.Array;
import java.util.Arrays;

public class LearnStrings {
    public static void main(String[] args) {
        String name = "algorihmas 365 technologies HSR layout";
        char ch = name.charAt(5);
        System.out.println(ch);

        //comparing 
        System.out.println();
        int returnVal = name.compareTo("algorihmas 365 technologies HSR layout");
        System.out.println(returnVal);

        // conver to char array
        System.out.println();
        char[] arr = name.toCharArray();
        System.out.println(arr);

        // convert char array back to String 
        System.out.println();
        String backToString = Arrays.toString(arr);
        System.out.println(backToString);

        // giving sunbstring based on index given
        System.out.println();
        String subString1 = name.substring(5);
        System.out.println(subString1);

        //replace a character in String 
        System.out.println();
        String replacedString = name.replace('a','*');
        System.out.println(replacedString);

        //compatre to ignore case 
        System.out.println();
        int retVal = name.compareToIgnoreCase("algorihmas 365 technologies HSR layout");
        System.out.println(retVal);
    }
}
