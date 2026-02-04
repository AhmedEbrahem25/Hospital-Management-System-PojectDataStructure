package datastructures;

public class NodeQueue {
    // Node class to represent each element in the queue
    public static class Node<T> {
        T data;          // Data to store
        Node<T> next;    // Reference to the next node

        public Node(T data) {
            this.data = data;
            this.next = null;
        }
    }
}
