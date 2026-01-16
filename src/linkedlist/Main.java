package linkedlist;

public class Main {
    public static void main(String[] args) {
        CustomLinkedList list = new CustomLinkedList();
        list.addAtTail(1);
        list.addAtTail(2);
        list.addAtTail(3);
        list.addAtTail(4);
        list.addAtTail(5);

        list.print();

        //rotate linked list
        int k = 2;

        list.rotate(k);

        list.print();
    }
}
