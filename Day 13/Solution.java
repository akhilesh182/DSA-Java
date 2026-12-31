
import java.util.HashSet;
import java.util.Set;

public class Solution {

    int val;
    Solution next;

    // Constructor
    Solution(int val) {
        this.val = val;
        this.next = null;
    }

    // Detect cycle
    public static boolean hasCycle(Solution head) {

        Set<Solution> st = new HashSet<>();

        Solution temp = head;

        while (temp != null) {

            if (st.contains(temp)) return true;

            st.add(temp);

            temp = temp.next;
        }

        return false;
    }

    public static void main(String[] args) {

        // Creating linked list
        Solution head = new Solution(10);
        head.next = new Solution(20);
        head.next.next = new Solution(30);
        head.next.next.next = new Solution(40);

        // Creating cycle
        head.next.next.next.next = head.next;

        // Calling method
        System.out.println(hasCycle(head));
    }
}
