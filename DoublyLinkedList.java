public class DoublyLinkedList {

    private Node begin;
    private Node end;

    public DoublyLinkedList() {
        this.begin = null;
        this.end = null;
    }


    public void insertValue(int value) {

        Node newNode = new Node(value);


        if (begin == null) {
            begin = newNode;
            end = newNode;
            return;
        }


        end.next = newNode;


        newNode.previous = end;

        end = newNode;
    }


    public void deleteValue(int value) {


        if (begin == null) {
            return;
        }

        Node current = begin;


        while (current != null && current.value != value) {
            current = current.next;
        }


        if (current == null) {
            return;
        }


        if (begin == end) {
            begin = null;
            end = null;
            return;
        }


        if (current == begin) {
            begin = current.next;
            begin.previous = null;
            current.next = null;
            return;
        }


        if (current == end) {
            end = current.previous;
            end.next = null;
            current.previous = null;
            return;
        }


        current.previous.next = current.next;
        current.next.previous = current.previous;


        current.next = null;
        current.previous = null;
    }

    public void printList() {

        Node current = begin;

        while (current != null) {

            System.out.print(current.value);

            if (current.next != null) {
                System.out.print(" <~> ");
            }

            current = current.next;
        }

        System.out.println();
    }


    public int getSize() {

        int size = 0;
        Node current = begin;

        while (current != null) {
            size++;
            current = current.next;
        }

        return size;
    }
}