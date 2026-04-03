/**
 * Assignment 1: Linked List operations and analyze time complexity
 * Author: Cheng-Hsu, Tsai (1113405013)
 * Date: 2026/04/04
 */
public class Algorithm_0324_Assignments_1 {

    // 對應老師簡報上的 Node 結構
    public static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // 1. Insert at Head -> 預期 O(1)
    public static Node insertAtHead(Node head, int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        System.out.println("Inserted " + data + " at the head.");
        return newNode; // 回傳新的 head
    }

    // 2. Insert at Tail -> 預期 O(n)
    public static Node insertAtTail(Node head, int data) {
        Node newNode = new Node(data);
        if (head == null) {
            System.out.println("Inserted " + data + " at the tail.");
            return newNode;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
        System.out.println("Inserted " + data + " at the tail.");
        return head; // 回傳原本的 head
    }

    // 3. Delete by Key -> 預期 O(n)
    public static Node delete(Node head, int key) {
        if (head == null) {
            System.out.println("List is empty. Cannot delete " + key + ".");
            return null;
        }

        // 如果要刪除的是第一個節點
        if (head.data == key) {
            System.out.println("Deleted " + key + " from the list.");
            return head.next;
        }

        Node temp = head;
        // 尋找目標節點的前一個節點
        while (temp.next != null && temp.next.data != key) {
            temp = temp.next;
        }

        // 跳過目標節點以進行刪除
        if (temp.next != null) {
            temp.next = temp.next.next;
            System.out.println("Deleted " + key + " from the list.");
        } else {
            System.out.println("Key " + key + " not found in the list.");
        }
        return head;
    }

    // 4. Search -> 預期 O(n)
    public static boolean search(Node head, int key) {
        Node temp = head;
        while (temp != null) {
            if (temp.data == key) {
                return true;
            }
            temp = temp.next;
        }
        return false;
    }

    // 走訪並印出串列 -> 預期 O(n)
    public static void printList(Node head) {
        Node temp = head;
        System.out.print("Current Linked List: ");
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
        System.out.println("-------------------------");
    }

    public static void main(String[] args) {
        System.out.println("=== Assignment 1: Linked List Operations Test ===");
        
        // 初始化空串列
        Node head = null; 

        head = insertAtHead(head, 30);
        head = insertAtHead(head, 20);
        head = insertAtHead(head, 10);
        printList(head); // 預期: 10 -> 20 -> 30 -> null

        head = insertAtTail(head, 40);
        printList(head); // 預期: 10 -> 20 -> 30 -> 40 -> null

        head = delete(head, 20);
        printList(head); // 預期: 10 -> 30 -> 40 -> null

        int searchKey = 30;
        System.out.println("Search for " + searchKey + ": " + (search(head, searchKey) ? "Found" : "Not Found"));
    }
}