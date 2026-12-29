
import java.util.HashMap;
import java.util.Map;

public class AnagramChecker {
    public static void main(String[] args) {

        // Declare two strings to check anagram
        String s = "ulalalalalaxulalalalalaz";
        String t = "lalulalalalazulalalalalax";

        // Create HashMap to store character and its frequency
        HashMap<Character, Integer> map = new HashMap<>();

        // Loop through the first string
        for(int i = 0; i < s.length(); i++){

            // Get character at the current index
            char ch = s.charAt(i);

            // Increase character frequency by 1
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        // Convert second string into character array and traverse it
        for(char ch : t.toCharArray()){

            // Decrease character frequency by 1
            map.put(ch, map.getOrDefault(ch, 0) - 1);
        }

        // Loop through all key-value pairs of HashMap
        for(Map.Entry<Character, Integer> x : map.entrySet()){

            // Check whether frequency is greater than 0
            // // if(x.getValue() > 0){
            //     System.out.println("it is not anagram");
            // // }

            // Print character (key) and its frequency (value)
            System.out.println(x.getKey() + " " + x.getValue());
        }
    }
}
