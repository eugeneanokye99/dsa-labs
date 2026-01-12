import java.util.Arrays;
import java.util.Scanner;
public class StringUtils {

    //Strings are immutable
    public static String reverse(String input) {
        //Hello -> olleH
        StringBuilder builder = new StringBuilder();
        for(int i = input.length() - 1; i >= 0; i--) {//O(n)
            builder.append(input.charAt(i));
        }
        return builder.toString();
    }

    public static String reverseSentence (String input) {
        //Programming is great -> great is Programming
        String[] words = input.split(" "); // ["Programming", "is", "great"]
        StringBuilder builder = new StringBuilder();
        for (int j = words.length - 1; j >= 0; j--) {
            builder.append(words[j]).append(" ");
        }

        return builder.toString().trim();
    }

    public static char getMaximumOccurringCharacter(String input) { // his eyes are blue -> e as maximum occurring character
        int[] freq = new int[256];
        char maxChar = input.charAt(0);
        int maxCount = 0;

        for(int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            System.out.println(c);
            freq[c]++;



            if (freq[c] > maxCount) {
                maxCount = freq[c];
                maxChar = c;
            }

        }


        return  maxChar;

    }

}
