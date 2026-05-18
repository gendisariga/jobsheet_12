public class DoublelinkedList11 {

    Node11 head;
    Node11 tail;

    public DoublelinkedList11() {
        head = null;
        tail = null;
    }

    boolean isEmpty() {
        return head == null;
    }

    void addFirst(Mahasiswa11 data) {

        Node11 newNode = new Node11(null, data, null);

        if (isEmpty()) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
    }

    void addLast(Mahasiswa11 data) {

        Node11 newNode = new Node11(null, data, null);

        if (isEmpty()) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    void insertAfter(String keyNim, Mahasiswa11 data) {

        Node11 current = head;

        while (current != null) {

            if (current.data.nim.equals(keyNim)) {

                Node11 newNode =
                        new Node11(current, data, current.next);

                if (current.next != null) {
                    current.next.prev = newNode;
                } else {
                    tail = newNode;
                }

                current.next = newNode;
                return;
            }

            current = current.next;
        }

        System.out.println("Data tidak ditemukan");
    }

    void print() {

        if (isEmpty()) {

            System.out.println("Linked List masih kosong");

        } else {

            Node11 current = head;

            while (current != null) {
                current.data.tampil();
                current = current.next;
            }
        }
    }

    void removeFirst() {

        if (isEmpty()) {

            System.out.println("Linked List kosong");

        } else if (head == tail) {

            head = tail = null;

        } else {

            head = head.next;
            head.prev = null;
        }
    }

    void removeLast() {

        if (isEmpty()) {

            System.out.println("Linked List kosong");

        } else if (head == tail) {

            head = tail = null;

        } else {

            tail = tail.prev;
            tail.next = null;
        }
    }
}