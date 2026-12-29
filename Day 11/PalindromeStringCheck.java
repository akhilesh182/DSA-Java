public class PalindromeStringCheck {
    public static void main(String[] args) {
        String s = "racecar";

        int st = 0;
        int end = s.length() - 1; //  String ki length return karta hai
        int f = 0;

        while (st <= end) {
            if(s.charAt(st) != s.charAt(end)){ // charAt() method: given index ka character return karta hai
                System.out.println("it is not palindrom");
                f = 1;
                break;
            }

            st++;
            end--;
        }

        if(f == 0){
            System.out.println("it is palindrome");
        }
    }
}