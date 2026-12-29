
import java.util.HashSet;
import java.util.Set;

public class HashSet_ {
    public static void main(String[] args) {

        Integer arr[] = {1,3,4,2,2,2,2,3,3,4,6,66,7,8,7,7,8,7,3};

//         Set<Integer> set = new HashSet<>();

//         for (int x : arr) {
//             set.add(x);
//         }

//         System.out.println(set.size());
        // System.out.println(set);
    



         for(int i = 0; i < arr.length; i++){
            if(arr[i] == -1) continue;

            for(int j = i + 1; j< arr.length; j++){


                if(arr[i] == arr[j]){
                    arr[j] = -1;
                }
            }
        }

        int count = 0;
        for(int x : arr){
            if(x != -1) count++;
        }

        System.out.println(count);




    }
    
}