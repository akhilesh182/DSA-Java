// Linked List Node Structure
class Node {
    int data;
    Node next;

    Node(int x) {
        data = x;
        next = null;
    }
}

class Solution {

    // Linked List mein key search karne ka method
    public boolean searchKey(Node head, int key) {

        Node temp = head; // First node par initialize kiya

        // Jab tak temp null nahi hota
        while (temp != null) {

            // Current node ka data key ke equal hai
            if (temp.data == key) {
                return true; // Key mil gayi
            }

            temp = temp.next; // Next node par move
        }

        return false; // Key nahi mili
    }
}

public class SearchinLinkedList {

    public static void main(String[] args) {

        // Array create kiya
        int arr[] = {10, 20, 30, 40, 50};

        // Array se Linked List create ki
        Node head = new Node(arr[0]);
        Node temp = head;

        for (int i = 1; i < arr.length; i++) {
            temp.next = new Node(arr[i]);
            temp = temp.next;
        }

        // Search key
        int key = 30;

        // Solution class ka object
        Solution obj = new Solution();

        // searchKey method call
        boolean ans = obj.searchKey(head, key);

        // Result print
        System.out.println(ans);
    }
}