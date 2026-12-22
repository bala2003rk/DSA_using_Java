package Linked_list.implementation;

// A singly circular node points forward and eventually back to head.
class SinglyCircularNode{
    int data;
    SinglyCircularNode next;

    SinglyCircularNode(int data){
        this.data = data;
    }
}

public class Singly_Circular_Linked_list {
    static SinglyCircularNode head;

    static void insertAtBegin(int data){
        SinglyCircularNode node = new SinglyCircularNode(data);
        if(head == null){
            head = node;
            node.next = node;
            return;
        }
        SinglyCircularNode tail = head;
        while(tail.next != head){
            tail = tail.next;
        }
        node.next = head;
        tail.next = node;
        head = node;
    }

    static void insertAtEnd(int data){
        SinglyCircularNode node = new SinglyCircularNode(data);
        if(head == null){
            head = node;
            node.next = node;
            return;
        }
        SinglyCircularNode tail = head;
        while(tail.next != head){
            tail = tail.next;
        }
        tail.next = node;
        node.next = head;
    }

    static void insertAtPosition(int data, int position){
        if(position < 0){
            return;
        }
        if(position == 0){
            insertAtBegin(data);
            return;
        }
        SinglyCircularNode temp = head;
        for(int i = 0; i < position - 1 && temp != null; i++){
            temp = temp.next;
            if(temp == head){
                return;
            }
        }
        if(temp == null || temp.next == head && position > length()){
            return;
        }
        SinglyCircularNode node = new SinglyCircularNode(data);
        node.next = temp.next;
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
        SinglyCircularNode tail = head;
        while(tail.next != head){
            tail = tail.next;
        }
        head = head.next;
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
        SinglyCircularNode temp = head;
        while(temp.next.next != head){
            temp = temp.next;
        }
        temp.next = head;
    }

    static void deleteAtPosition(int position){
        if(position < 0 || head == null){
            return;
        }
        if(position == 0){
            deleteAtBegin();
            return;
        }
        SinglyCircularNode temp = head;
        for(int i = 0; i < position - 1; i++){
            temp = temp.next;
            if(temp == head){
                return;
            }
        }
        if(temp.next == head){
            return;
        }
        temp.next = temp.next.next;
    }

    static void clear(){
        head = null;
    }

    static boolean updateNodeValue(int position, int newData){
        SinglyCircularNode temp = nodeAt(position);
        if(temp == null){
            return false;
        }
        temp.data = newData;
        return true;
    }

    static SinglyCircularNode nodeAt(int position){
        if(position < 0 || head == null){
            return null;
        }
        SinglyCircularNode temp = head;
        for(int i = 0; i < position; i++){
            temp = temp.next;
            if(temp == head){
                return null;
            }
        }
        return temp;
    }

    static void display(){
        if(head == null){
            return;
        }
        SinglyCircularNode temp = head;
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
        SinglyCircularNode temp = head;
        do{
            if(temp.data == data){
                return position;
            }
            temp = temp.next;
            position++;
        }while(temp != head);
        return -1;
    }

    static SinglyCircularNode search(int data){
        if(head == null){
            return null;
        }
        SinglyCircularNode temp = head;
        do{
            if(temp.data == data){
                return temp;
            }
            temp = temp.next;
        }while(temp != head);
        return null;
    }

    static void reverse(){
        if(head == null || head.next == head){
            return;
        }
        SinglyCircularNode tail = head;
        while(tail.next != head){
            tail = tail.next;
        }
        SinglyCircularNode previous = tail;
        SinglyCircularNode current = head;
        do{
            SinglyCircularNode next = current.next;
            current.next = previous;
            previous = current;
            current = next;
        }while(current != head);
        head = previous;
    }

    static int length(){
        if(head == null){
            return 0;
        }
        int count = 0;
        SinglyCircularNode temp = head;
        do{
            count++;
            temp = temp.next;
        }while(temp != head);
        return count;
    }

    static SinglyCircularNode middleNode(){
        if(head == null){
            return null;
        }
        SinglyCircularNode slow = head;
        SinglyCircularNode fast = head;
        do{
            slow = slow.next;
            fast = fast.next;
            if(fast != head){
                fast = fast.next;
            }
        }while(fast != head);
        return slow;
    }

    static void sort(){
        if(head == null){
            return;
        }
        SinglyCircularNode i = head;
        do{
            SinglyCircularNode minimum = i;
            SinglyCircularNode j = i.next;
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
        SinglyCircularNode temp = head.next;
        while(temp != null && temp != head){
            temp = temp.next;
        }
        return temp == head;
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
