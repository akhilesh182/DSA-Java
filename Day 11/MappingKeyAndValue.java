import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class MappingKeyAndValue {
    public static void main(String[] args) {
        int []arr = {12,5,5,8,3,3,9,1,7,7,4,6,6,2,0,0,12,15,8,32,5,5,3,9,4,11,7,89,2};

        HashMap<Integer, Integer> map = new HashMap<>();

        // HashSet<Integer> set = new HashSet<>();

        // for(int x : arr){
        //     set.add(x);
        // }

        // for(int x : set){
        //     System.out.println(x);
        // }

        // System.out.println();

        for(int x : arr){
            map.put(x, map.getOrDefault(x, 0) + 1);
        }

        // for(int x : map.keySet()){
        //     System.out.println(x);
        // }

        // for(int x : map.values()){
        //     System.out.println(x);
        // }

        // Print Key and Value (Number and Frequency)
        for(Map.Entry<Integer, Integer> x : map.entrySet()){
            System.out.println(x.getKey() + " = " + x.getValue());
        }

        // for(int i = 0; i < arr.length; i++){
        //     int count = 0;
        //     for(int j = 0; j < arr.length; j++){
        //         if(arr[i] == arr[j]) count++;
        //     }
        //     System.out.println(arr[i] + " " + count);
        // }
    }
}