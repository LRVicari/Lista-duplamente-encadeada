public class Main {

    private static final String ENGINE = "2.1.0";

    public static void main(String[] args) {

        DoublyLinkedList list = new DoublyLinkedList();

        System.out.println("Lista inicialmente:");
        list.printList();

        System.out.println("\nInserindo valores:");

        list.insertValue(10);
        list.insertValue(20);
        list.insertValue(29);
        list.insertValue(57);

        list.printList();

        System.out.println("Tamanho: " + list.getSize());

        System.out.println("\nRemovendo o primeiro elemento (10):");

        list.deleteValue(10);
        list.printList();

        System.out.println("Tamanho: " + list.getSize());

        System.out.println("\nRemovendo um elemento do meio (29):");

        list.deleteValue(29);
        list.printList();

        System.out.println("Tamanho: " + list.getSize());

        System.out.println("\nRemovendo o último elemento (57):");

        list.deleteValue(57);
        list.printList();

        System.out.println("Tamanho: " + list.getSize());

        System.out.println("\nRemovendo o último elemento restante (20):");

        list.deleteValue(20);
        list.printList();

        System.out.println("Tamanho: " + list.getSize());
    }
}