package datastructures;

import java.util.ArrayList;

public class PriorityQueue<T extends Comparable<T>> {
    private ArrayList<T> heap;

    // Constructor to initialize the PriorityQueue
    public PriorityQueue() {
        heap = new ArrayList<>();
    }

    // Add an element to the PriorityQueue
    public void add(T element) {
        heap.add(element); // Add the new element at the end of the heap
        siftUp(heap.size() - 1); // Restore the heap property
    }

    // Remove and return the element with the highest priority (smallest element)
    public T poll() {
        if (heap.isEmpty()) {
            return null; // Return null if the heap is empty
        }

        T root = heap.get(0); // The root element has the highest priority
        T lastElement = heap.remove(heap.size() - 1); // Remove the last element

        if (!heap.isEmpty()) {
            heap.set(0, lastElement); // Move the last element to the root
            siftDown(0); // Restore the heap property
        }

        return root;
    }
    public void remove(int index) {
        if (index < 0 || index >= heap.size()) {
            throw new IndexOutOfBoundsException("Index out of bounds");
        }

        // Move the last element to the index to remove the target element
        T lastElement = heap.remove(heap.size() - 1);
        if (index < heap.size()) {
            heap.set(index, lastElement);
            siftDown(index); // Restore the heap property
        }
    }

    // Peek at the element with the highest priority without removing it
    public T peek() {
        if (heap.isEmpty()) {
            return null; // Return null if the heap is empty
        }
        return heap.get(0); // Return the root element
    }

    // Check if the PriorityQueue is empty
    public boolean isEmpty() {
        return heap.isEmpty();
    }

    // Get the size of the PriorityQueue
    public int size() {
        return heap.size();
    }

    // Helper method to restore the heap property by sifting up
    private void siftUp(int index) {
        while (index > 0) {
            int parentIndex = (index - 1) / 2;
            if (heap.get(index).compareTo(heap.get(parentIndex)) < 0) {
                swap(index, parentIndex); // Swap if the current element is smaller than its parent
                index = parentIndex; // Move up to the parent's position
            } else {
                break; // Heap property is restored
            }
        }
    }

    // Helper method to restore the heap property by sifting down
    private void siftDown(int index) {
        int size = heap.size();

        while (true) {
            int leftChild = 2 * index + 1;
            int rightChild = 2 * index + 2;
            int smallest = index;

            // Check if the left child exists and has a smaller value
            if (leftChild < size && heap.get(leftChild).compareTo(heap.get(smallest)) < 0) {
                smallest = leftChild;
            }

            // Check if the right child exists and has a smaller value
            if (rightChild < size && heap.get(rightChild).compareTo(heap.get(smallest)) < 0) {
                smallest = rightChild;
            }

            // If the smallest element is not the current element, swap and continue
            if (smallest != index) {
                swap(index, smallest);
                index = smallest; // Move down to the smallest child's position
            } else {
                break; // Heap property is restored
            }
        }
    }
    // Get an element at a specific index in the PriorityQueue
    public T get(int index) {
        if (index < 0 || index >= heap.size()) {
            throw new IndexOutOfBoundsException("Index out of bounds");
        }
        return heap.get(index);
    }

    // Helper method to swap two elements in the heap
    private void swap(int i, int j) {
        T temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }

    @Override
    public String toString() {
        return heap.toString(); // Return the heap as a string for debugging purposes
    }


}
