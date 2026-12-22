package Linked_list.Implementation;

// A doubly linked node stores references to both neighboring nodes.
class DoublyNode{
    int data;
    DoublyNode previous;
    DoublyNode next;

    DoublyNode(int data){
        this.data = data;
    }
}

public class Doubly_Linked_list {
    static DoublyNode head;
    static DoublyNode tail;

    static void insertAtBegin(int data){
        DoublyNode node = new DoublyNode(data);
        if(head == null){
            head = tail = node;
            return;
        }
        node.next = head;
        head.previous = node;
        head = node;
    }

    static void insertAtEnd(int data){
        DoublyNode node = new DoublyNode(data);
        if(tail == null){
            head = tail = node;
            return;
        }
        tail.next = node;
        node.previous = tail;
        tail = node;
    }

    static void insertAtPosition(int data, int position){
        if(position < 0){
            System.out.println("Position out of bounds");
            return;
        }
        if(position == 0){
            insertAtBegin(data);
            return;
        }
        DoublyNode temp = head;
        for(int i = 0; i < position - 1 && temp != null; i++){
            temp = temp.next;
        }
        if(temp == null){
            System.out.println("Position out of bounds");
            return;
        }
        DoublyNode node = new DoublyNode(data);
        node.next = temp.next;
        node.previous = temp;
        if(temp.next == null){
            tail = node;
        }else{
            temp.next.previous = node;
        }
        temp.next = node;
    }

    static void deleteAtBegin(){
        if(head == null){
            return;
        }
        head = head.next;
        if(head == null){
            tail = null;
        }else{
            head.previous = null;
        }
    }

    static void deleteAtEnd(){
        if(tail == null){
            return;
        }
        tail = tail.previous;
        if(tail == null){
            head = null;
        }else{
            tail.next = null;
        }
    }

    static void deleteAtPosition(int position){
        if(position < 0 || head == null){
            return;
        }
        if(position == 0){
            deleteAtBegin();
            return;
        }
        DoublyNode temp = head;
        for(int i = 0; i < position && temp != null; i++){
            temp = temp.next;
        }
        if(temp == null){
            return;
        }
        if(temp.next == null){
            deleteAtEnd();
            return;
        }
        temp.previous.next = temp.next;
        temp.next.previous = temp.previous;
    }

    static void clear(){
        head = tail = null;
    }

    static boolean updateNodeValue(int position, int newData){
        DoublyNode temp = nodeAt(position);
        if(temp == null){
            return false;
        }
        temp.data = newData;
        return true;
    }

    static DoublyNode nodeAt(int position){
        if(position < 0){
            return null;
        }
        DoublyNode temp = head;
        for(int i = 0; i < position && temp != null; i++){
            temp = temp.next;
        }
        return temp;
    }

    static void display(){
        for(DoublyNode temp = head; temp != null; temp = temp.next){
            System.out.print(temp.data + " ");
        }
    }

    static boolean contains(int data){
        return search(data) != null;
    }

    static int findPosition(int data){
        int position = 0;
        for(DoublyNode temp = head; temp != null; temp = temp.next, position++){
            if(temp.data == data){
                return position;
            }
        }
        return -1;
    }

    static DoublyNode search(int data){
        for(DoublyNode temp = head; temp != null; temp = temp.next){
            if(temp.data == data){
                return temp;
            }
        }
        return null;
    }

    static void reverse(){
        DoublyNode temp = head;
        tail = head;
        while(temp != null){
            DoublyNode next = temp.next;
            temp.next = temp.previous;
            temp.previous = next;
            head = temp;
            temp = next;
        }
    }

    static int length(){
        int count = 0;
        for(DoublyNode temp = head; temp != null; temp = temp.next){
            count++;
        }
        return count;
    }

    static DoublyNode middleNode(){
        DoublyNode slow = head;
        DoublyNode fast = head;
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    // Swaps values to keep the sort implementation small and clear.
    static void sort(){
        if(head == null){
            return;
        }
        for(DoublyNode i = head; i != null; i = i.next){
            DoublyNode minimum = i;
            for(DoublyNode j = i.next; j != null; j = j.next){
                if(j.data < minimum.data){
                    minimum = j;
                }
            }
            if(minimum != i){
                int value = i.data;
                i.data = minimum.data;
                minimum.data = value;
            }
        }
    }

    static boolean hasCycle(){
        DoublyNode slow = head;
        DoublyNode fast = head;
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
            if(slow == fast){
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args){
        insertAtEnd(2);
        insertAtEnd(4);
        insertAtEnd(1);
        insertAtEnd(3);
        System.out.print("List: ");
        display();
        System.out.println();
        reverse();
        System.out.print("Reversed: ");
        display();
        System.out.println();
        sort();
        System.out.print("Sorted: ");
        display();
        System.out.println();
        System.out.println("Search 3: " + (search(3) != null));
        System.out.println("Position of 3: " + findPosition(3));
        System.out.println("Length: " + length());
        System.out.println("Middle: " + (middleNode() != null ? middleNode().data : "Empty"));
        updateNodeValue(1, 20);
        clear();
        System.out.println("Length after clear: " + length());
    }
}
