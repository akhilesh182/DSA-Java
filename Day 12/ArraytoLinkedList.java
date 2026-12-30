// Node class: Linked List ka ek node banata hai
class Node {
    int data;      // Node ke andar value store hogi
    Node next;     // Next node ka address store hoga

    Node(int d) {  // Constructor
        data = d;
        next = null;
    }
}

class Solution {

    public Node arrayToList(int arr[]) {

        // Dummy node create kiya
        Node head = new Node(-1);

        // Temp ko head par point karaya
        Node temp = head;

        // Array ke har element ko access karne ke liye
        for (int x : arr) {

            // New node create kiya
            Node n1 = new Node(x);

            // Current node ke next mein new node connect kiya
            temp.next = n1;

            // Temp ko next node par move kiya
            temp = temp.next;
        }

        // Dummy node ko skip karke actual linked list return ki
        return head.next;
    }
}

public class ArraytoLinkedList {

    public static void main(String[] args) {

        int arr[] = {10, 20, 30, 40, 50};

        Solution obj = new Solution();

        // Method calling
        Node head = obj.arrayToList(arr);

        // Linked List print karne ke liye
        while (head != null) {

            System.out.print(head.data + " -> ");

            head = head.next;
        }

        System.out.println("null");
    }
}