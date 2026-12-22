package Linked_list.Implementation;

// A node stores one value and a reference to the next node in the list.
class Node{
    int data;
    Node next;

    Node(int data){
        this.data = data;
    }
}
public class Singly_Linked_list {

    // head points to the first node; it is null when the list is empty.
    static Node head;

    // Inserts a new node at the start of the list.
    static void insertAtBegin(int data){
        Node node = new Node(data);
        if(head == null){
            head = node;
            return;
        }
        node.next = head;
        head = node;
    }

    // Inserts a node at a zero-based position.
    static void insertAtPosition(int data, int position){
        Node node = new Node(data);
        if(position == 0){
            node.next = head;
            head = node;
            return;
        }
        Node temp = head;
        for(int i=0; i<position-1; i++){
            if(temp == null){
                System.out.println("Position out of bounds");
                return;
            }
            temp = temp.next;
        }
        node.next = temp.next;
        temp.next = node;
    }

    // Inserts a new node after the last node.
    static void insertAtEnd(int data){
        Node node = new Node(data);
        if(head == null){
            head = node;
            return;
        }
        Node temp = head;
        while(temp.next != null){
            temp = temp.next;
        }
        temp.next = node;
    }

    // Removes the first node.
    static void deleteAtBegin(){
        if(head == null){
            return;
        }
        head = head.next;
    }

    // Removes the last node.
    static void deleteAtEnd(){
        if(head == null){
            return;
        }
        if(head.next == null){
            head = null;
            return;
        }
        Node temp = head;
        while(temp.next.next != null){
            temp = temp.next;
        }
        temp.next = null;
    }

    // Removes the node at a zero-based position.
    static void deleteAtPosition(int position){
        if(head == null){
            return;
        }
        if(position == 0){
            head = head.next;
            return;
        }
        Node temp = head;
        for(int i=0; i<position-1; i++){
            if(temp == null){
                System.out.println("Position out of bounds");
                return;
            }
            temp = temp.next;
        }
        if(temp.next == null){
            System.out.println("Position out of bounds");
            return;
        }
        temp.next = temp.next.next;
    }

    // Removes every node by making the list empty.
    static void clear(){
        head = null;
    }

    // Updates the value at a zero-based position.
    static boolean updateNodeValue(int position, int newData){
        if(position < 0){
            return false;
        }

        Node temp = head;
        int currentPosition = 0;
        while(temp != null && currentPosition < position){
            temp = temp.next;
            currentPosition++;
        }

        if(temp == null){
            return false;
        }
        temp.data = newData;
        return true;
    }

    // Prints the list from head to the end.
    static void display(){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }

    // Checks whether the list contains a value.
    static boolean contains(int data){
        Node temp = head;
        while(temp != null){
            if(temp.data == data){
                return true;
            }
            temp = temp.next;
        }
        return false;
    }

    // Returns the zero-based position of a value, or -1 if not found.
    static int findPosition(int data){
        Node temp = head;
        int position = 0;
        while(temp != null){
            if(temp.data == data){
                return position;
            }
            temp = temp.next;
            position++;
        }
        return -1;
    }

    // Searches for a value and returns its node, or null if not found.
    static Node search(int data){
        Node temp = head;
        while(temp != null){
            if(temp.data == data){
                return temp;
            }
            temp = temp.next;
        }
        return null;
    }

    // Reverses links so the original last node becomes head.
    static void reverse(){
        Node previous = null;
        Node current = head;
        while(current != null){
            Node next = current.next;
            current.next = previous;
            previous = current;
            current = next;
        }
        head = previous;
    }

    // Counts the number of nodes in the list.
    static int length(){
        int count = 0;
        Node temp = head;
        while(temp != null){
            count++;
            temp = temp.next;
        }
        return count;
    }

    // Finds the middle node using slow and fast pointers.
    static Node middleNode(){
        if(head == null){
            return null;
        }
        Node slow = head;
        Node fast = head;
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    // Sorts the list in ascending order using merge sort.
    static void sort(){
        head = mergeSort(head);
    }

    // Recursively divides the list into two halves.
    static Node mergeSort(Node currentHead){
        if(currentHead == null || currentHead.next == null){
            return currentHead;
        }

        Node middle = middleNode(currentHead);
        Node secondHalf = middle.next;
        middle.next = null;

        Node left = mergeSort(currentHead);
        Node right = mergeSort(secondHalf);
        return merge(left, right);
    }

    // Returns the middle of a sublist for merge sort.
    static Node middleNode(Node start){
        Node slow = start;
        Node fast = start.next;
        while(fast != null){
            fast = fast.next;
            if(fast != null){
                slow = slow.next;
                fast = fast.next;
            }
        }
        return slow;
    }

    // Merges two sorted sublists into one sorted list.
    static Node merge(Node left, Node right){
        Node dummy = new Node(0);
        Node tail = dummy;

        while(left != null && right != null){
            if(left.data <= right.data){
                tail.next = left;
                left = left.next;
            }else{
                tail.next = right;
                right = right.next;
            }
            tail = tail.next;
        }

        if(left != null){
            tail.next = left;
        }else{
            tail.next = right;
        }
        return dummy.next;
    }

    // Uses Floyd's slow and fast pointers to detect a cycle.
    static boolean hasCycle(){
        Node slow = head;
        Node fast = head;
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
            if(slow == fast){
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        head = null;
        insertAtEnd(2);
        insertAtEnd(4);
        insertAtEnd(1);
        insertAtEnd(3);

        display();
        System.out.println();

        Node searchResult = search(4);
        System.out.println("Search 4: " + (searchResult != null ? searchResult.data : "Not found"));
        System.out.println("Contains 3: " + contains(3));
        System.out.println("Position of 3: " + findPosition(3));
        System.out.println("Length: " + length());
        System.out.println("Middle node: " + (middleNode() != null ? middleNode().data : "Empty"));

        reverse();
        System.out.print("Reverse: ");
        display();
        System.out.println();

        sort();
        System.out.print("Sorted: ");
        display();
        System.out.println();

        System.out.println("Cycle detected: " + hasCycle());

        Node tail = head;
        while(tail.next != null){
            tail = tail.next;
        }
        tail.next = head;
        System.out.println("Cycle detected after creating cycle: " + hasCycle());
        tail.next = null;

        System.out.println("Update position 1: " + updateNodeValue(1, 20));
        System.out.print("After update: ");
        display();
        System.out.println();

        clear();
        System.out.println("Length after clear: " + length());
    }
}
