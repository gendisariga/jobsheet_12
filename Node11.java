public class Node11 {

    Mahasiswa11 data;
    Node11 prev;
    Node11 next;

    Node11(Node11 prev, Mahasiswa11 data, Node11 next) {
        this.prev = prev;
        this.data = data;
        this.next = next;
    }
    Node11(Mahasiswa11 data) {
        this.data = data;
    }
}
