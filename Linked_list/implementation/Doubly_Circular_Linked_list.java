package Linked_list.implementation;

// A doubly circular node links to both neighbors, including around the ends.
class DoublyCircularNode{
    int data;
    DoublyCircularNode previous;
    DoublyCircularNode next;

    DoublyCircularNode(int data){
        this.data = data;
    }
}

public class Doubly_Circular_Linked_list {
    static DoublyCircularNode head;

    static void insertAtBegin(int data){
        DoublyCircularNode node = new DoublyCircularNode(data);
        if(head == null){
            head = node;
            node.next = node;
            node.previous = node;
            return;
        }
        DoublyCircularNode tail = head.previous;
        node.next = head;
        node.previous = tail;
        tail.next = node;
        head.previous = node;
        head = node;
    }

    static void insertAtEnd(int data){
        if(head == null){
            insertAtBegin(data);
            return;
        }
        DoublyCircularNode tail = head.previous;
        DoublyCircularNode node = new DoublyCircularNode(data);
        node.next = head;
        node.previous = tail;
        tail.next = node;
        head.previous = node;
    }

    static void insertAtPosition(int data, int position){
        if(position < 0){
            return;
        }
        if(position == 0){
            insertAtBegin(data);
            return;
        }
        if(position > length()){
            return;
        }
        if(position == length()){
            insertAtEnd(data);
            return;
        }
        DoublyCircularNode temp = head;
        for(int i = 0; i < position - 1; i++){
            temp = temp.next;
        }
        DoublyCircularNode node = new DoublyCircularNode(data);
        node.next = temp.next;
        node.previous = temp;
        temp.next.previous = node;
        temp.next = node;
    }

    static void deleteAtBegin(){
        if(head == null){
            return;
        }
        if(head.next == head){
            head = null;
            return;
        }
        DoublyCircularNode tail = head.previous;
        head = head.next;
        head.previous = tail;
        tail.next = head;
    }

    static void deleteAtEnd(){
        if(head == null){
            return;
        }
        if(head.next == head){
            head = null;
            return;
        }
        DoublyCircularNode tail = head.previous.previous;
        tail.next = head;
        head.previous = tail;
    }

    static void deleteAtPosition(int position){
        if(position < 0 || head == null || position >= length()){
            return;
        }
        if(position == 0){
            deleteAtBegin();
            return;
        }
        if(position == length() - 1){
            deleteAtEnd();
            return;
        }
        DoublyCircularNode temp = head;
        for(int i = 0; i < position; i++){
            temp = temp.next;
        }
        temp.previous.next = temp.next;
        temp.next.previous = temp.previous;
    }

    static void clear(){
        head = null;
    }

    static boolean updateNodeValue(int position, int newData){
        DoublyCircularNode temp = nodeAt(position);
        if(temp == null){
            return false;
        }
        temp.data = newData;
        return true;
    }

    static DoublyCircularNode nodeAt(int position){
        if(position < 0 || head == null || position >= length()){
            return null;
        }
        DoublyCircularNode temp = head;
        for(int i = 0; i < position; i++){
            temp = temp.next;
        }
        return temp;
    }

    static void display(){
        if(head == null){
            return;
        }
        DoublyCircularNode temp = head;
        do{
            System.out.print(temp.data + " ");
            temp = temp.next;
        }while(temp != head);
    }

    static boolean contains(int data){
        return search(data) != null;
    }

    static int findPosition(int data){
        if(head == null){
            return -1;
        }
        int position = 0;
        DoublyCircularNode temp = head;
        do{
            if(temp.data == data){
                return position;
            }
            temp = temp.next;
            position++;
        }while(temp != head);
        return -1;
    }

    static DoublyCircularNode search(int data){
        if(head == null){
            return null;
        }
        DoublyCircularNode temp = head;
        do{
            if(temp.data == data){
                return temp;
            }
            temp = temp.next;
        }while(temp != head);
        return null;
    }

    static void reverse(){
        if(head == null){
            return;
        }
        DoublyCircularNode originalTail = head.previous;
        DoublyCircularNode current = head;
        do{
            DoublyCircularNode next = current.next;
            current.next = current.previous;
            current.previous = next;
            current = next;
        }while(current != head);
        head = originalTail;
    }

    static int length(){
        if(head == null){
            return 0;
        }
        int count = 0;
        DoublyCircularNode temp = head;
        do{
            count++;
            temp = temp.next;
        }while(temp != head);
        return count;
    }

    static DoublyCircularNode middleNode(){
        if(head == null){
            return null;
        }
        int size = length();
        DoublyCircularNode temp = head;
        for(int i = 0; i < size / 2; i++){
            temp = temp.next;
        }
        return temp;
    }

    static void sort(){
        if(head == null){
            return;
        }
        DoublyCircularNode i = head;
        do{
            DoublyCircularNode minimum = i;
            DoublyCircularNode j = i.next;
            while(j != head){
                if(j.data < minimum.data){
                    minimum = j;
                }
                j = j.next;
            }
            if(minimum != i){
                int value = i.data;
                i.data = minimum.data;
                minimum.data = value;
            }
            i = i.next;
        }while(i != head);
    }

    static boolean hasCycle(){
        if(head == null){
            return false;
        }
        return head.previous != null && head.previous.next == head;
    }

    public static void main(String[] args){
        insertAtEnd(2);
        insertAtEnd(4);
        insertAtEnd(1);
        insertAtEnd(3);
        display();
        System.out.println();
        reverse();
        display();
        System.out.println();
        sort();
        display();
        System.out.println();
        System.out.println("Cycle: " + hasCycle());
        clear();
    }
}
