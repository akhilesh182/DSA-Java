import java.util.HashSet;

public class UniqueSet{
    public static void main(String[] args) {
        int []arr = {12,5,8,5,3,9,1,7,8,4,6,2,2,15,32,9,11,0,0};

        HashSet<Integer> set = new HashSet<>();

        for(int x : arr){
            set.add(x); // add() method: Set mein unique element add karta hai, duplicate ko ignore karta hai
        }

        for(int x : set){
            System.out.println(x); // unique elements print karta hai
        }
    }
}