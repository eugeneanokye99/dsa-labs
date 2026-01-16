package linkedlist;

public class CustomLinkedList {

    ListNode head = null;

    ListNode tail = null;

    int size = 0;

    public CustomLinkedList() {

    }

    public int get(int index) {

        if (index < 0 || index >= size) return -1;

        ListNode currentNode = head;

        for (int i = 0; i < index; i++) {

            currentNode = currentNode.next;

        }

        return currentNode.val;

    }

    public void addAtHead(int val) {

        ListNode newHead = new ListNode(val);

        newHead.next = head;

        head = newHead;

        if (size == 0) {

            tail = newHead;

        }

        size++;

    }

    public void addAtTail(int val) {

        ListNode newTail = new ListNode(val);

        if (size == 0) {

            head = newTail;

            tail = newTail;

        } else {

            tail.next = newTail;

            tail = newTail;

        }

        size++;

    }

    public void addAtIndex(int index, int val) {

        if (index < 0 || index > size) return;

        if (index == 0) {

            addAtHead(val);

        } else if (index == size) {

            addAtTail(val);

        } else {

            ListNode currentNode = head;

            for (int i = 0; i < index - 1; i++) {

                currentNode = currentNode.next;

            }

            ListNode newNode = new ListNode(val);

            newNode.next = currentNode.next;

            currentNode.next = newNode;

            size++;

        }

    }

    public void deleteAtIndex(int index) {

        if (index < 0 || index >= size) return;

        if (index == 0) {

            head = head.next;

            if (size == 1) {

                tail = null;

            }

        } else {

            ListNode currentNode = head;

            for (int i = 0; i < index - 1; i++) {

                currentNode = currentNode.next;

            }

            currentNode.next = currentNode.next.next;

            if (index == size - 1) {

                tail = currentNode;

            }

        }

        size--;

    }

    public void print() {
        if (head == null) {
            System.out.println("Empty list");
            return;
        }
        ListNode current = head;
        while (current != null) {
            System.out.print(current.val);
            if (current.next != null) {
                System.out.print("→");
            }
            current = current.next;
        }
        System.out.println();
    }


    public void rotate(int k) {
        if (head == null || head.next == null || k == 0) return;

        // Find length and tail
        ListNode tail = head;
        int length = 1;

        while (tail.next != null) {
            tail = tail.next;
            length++;
        }

        // Normalize k
        k = k % length;
        if (k == 0) return;

        //  Make list circular
        tail.next = head;

        //  Find new tail (length - k - 1 steps)
        int stepsToNewTail = length - k;
        ListNode newTail = head;

        for (int i = 1; i < stepsToNewTail; i++) {
            newTail = newTail.next;
        }

        //  Break the circle
        head = newTail.next;
        newTail.next = null;
    }

}
 