
// class Node {

//     int data;
//     Node next;

//     Node(int x) {
//         data = x;
//         next = null;
//     }
// }

class Solution {

    int getMiddle(Node head) {

        Node fast = head;
        Node slow = head;

        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;
        }

        return slow.data;
    }
}

public class MiddleofLinkedList {

    public static void main(String[] args) {

        int arr[] = {10, 20, 30, 40, 50};

        Node head = new Node(arr[0]);
        Node temp = head;

        for (int i = 1; i < arr.length; i++) {
            temp.next = new Node(arr[i]);
            temp = temp.next;
        }
        Solution obj = new Solution();

        System.out.println("Middle Element: " + obj.getMiddle(head));
    }
}
