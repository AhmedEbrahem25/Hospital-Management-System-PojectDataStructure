package datastructures;

// Custom Queue implementation using LinkedList
public class Queue<T> {
    private NodeQueue.Node<T> front; // Front of the queue
    private  NodeQueue.Node<T> rear;  // Rear of the queue
    private int size;      // Size of the queue

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public NodeQueue.Node<T> getFront() {
        return front;
    }

    public void setFront(NodeQueue.Node<T> front) {
        this.front = front;
    }

    public NodeQueue.Node<T> getRear() {
        return rear;
    }

    public void setRear(NodeQueue.Node<T> rear) {
        this.rear = rear;
    }




    // Constructor to initialize an empty queue
    public Queue() {
        this.front = null;
        this.rear = null;
        this.size = 0;
    }
    public void reset() {
        this.front = null;
        this.rear = null;
        this.size = 0;
    }



        // Method to check if the queue is empty
    public boolean isEmpty() {
        return size == 0;
    }

    // Method to add an element to the queue (enqueue operation)
    public void enqueue(T data) {
        NodeQueue.Node<T> newNode = new  NodeQueue.Node<>(data);
        if (rear != null) {
            rear.next = newNode; // Link the old rear to the new node
        }
        rear = newNode; // Rear now points to the new node

        if (front == null) {
            front = newNode; // If the queue was empty, the new node is also the front
        }

        size++; // Increment the size
    }

    // Method to remove an element from the queue (dequeue operation)
    public T dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }

        T data = front.data; // Get the data at the front
        front = front.next;  // Move the front to the next node

        if (front == null) {
            rear = null; // If the queue is empty after dequeue, set rear to null
        }

        size--; // Decrement the size
        return data;
    }


    public boolean remove(T data) {
        if (isEmpty()) {
            return false; // Queue is empty, nothing to remove
        }

        // Special case: If the front node is the one to be removed
        if (front.data.equals(data)) {
            dequeue(); // Remove the front element
            return true;
        }

        // Traverse through the queue to find the node to remove
        NodeQueue.Node<T> current = front;
        while (current.next != null) {
            if (current.next.data.equals(data)) {
                current.next = current.next.next; // Skip the node to remove
                size--; // Decrement size
                return true;
            }
            current = current.next;
        }

        return false; // Data not found in the queue
    }

    // Method to get the front element without removing it
    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        return front.data; // Return the data at the front without removing it
    }

    // Method to get the size of the queue
    public int size() {
        return size;
    }
    public void reset(Queue<T> queue) {
        queue.front = null;  // Set the front to null
        queue.rear = null;   // Set the rear to null
        queue.size = 0;      // Reset the size to 0
    }


    // Method to display all elements in the queue
    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }

        NodeQueue.Node<T> current = front;
        while (current != null) {
            System.out.println(current.data + " ");
            current = current.next;
        }
        System.out.println();
    }
}

