// Linked List Node Structure
class Node {
    int data;       // Node ki value store hogi
    Node next;      // Next node ka address store hoga

    Node(int val) { // Constructor
        data = val; // Data mein value assign ki
        next = null; // Initially next null rahega
    }
}

class Solution {

    // Linked List print karne ka method
    void printList(Node head) {

        Node temp = head; // Temp ko first node par rakha

        // Jab tak temp null nahi hota, loop chalega
        while (temp != null) {

            System.out.print(temp.data + " "); // Current node ka data print

            temp = temp.next; // Next node par move karna
        }
    }
}

public class PrintLinkedList {

    public static void main(String[] args) {

        // Array create kiya
        int arr[] = {10, 20, 30, 40, 50};

        // First element se first node create kiya
        Node head = new Node(arr[0]);

        // Temp ko head par initialize kiya
        Node temp = head;

        // Array ke remaining elements se nodes create karna
        for (int i = 1; i < arr.length; i++) {

            temp.next = new Node(arr[i]); // New node ko connect kiya

            temp = temp.next; // Temp ko next node par move kiya
        }

        // Solution class ka object create kiya
        Solution obj = new Solution();

        // printList method call kiya aur head pass kiya
        obj.printList(head);
    }
}