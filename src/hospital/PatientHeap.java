package hospital;

import java.util.Arrays;
import java.util.NoSuchElementException;

/**
 * Own implementation of a priority queue (binary heap), not taken from algs4.
 * The most urgent patient is always at heap[1].
 * Parent of k is k/2, children of k are 2k and 2k+1.
 */
public class PatientHeap {
    private Patient[] heap = new Patient[16];   // heap[0] is not used
    private int size = 0;

    public boolean isEmpty() { return size == 0; }

    public int size() { return size; }

    /** Add at the end, then move up. O(log N) */
    public void insert(Patient p) {
        if (size + 1 == heap.length) heap = Arrays.copyOf(heap, 2 * heap.length);
        heap[++size] = p;
        swim(size);
    }

    /** Take the root, put the last patient there, then move it down. O(log N) */
    public Patient removeMin() {
        if (isEmpty()) throw new NoSuchElementException("No patients waiting");
        Patient min = heap[1];
        swap(1, size);
        heap[size--] = null;
        sink(1);
        return min;
    }

    /** Copy of the waiting patients, in heap order (not sorted). */
    public Patient[] toArray() { return Arrays.copyOfRange(heap, 1, size + 1); }

    /** Move the patient at position k UP while it is more urgent than its parent. */
    private void swim(int k) {
        while (k > 1 && less(k, k / 2)) {
            swap(k, k / 2);
            k = k / 2;
        }
    }

    /** Move the patient at position k DOWN while one of its children is more urgent. */
    private void sink(int k) {
        while (2 * k <= size) {
            int child = 2 * k;                                    // left child
            if (child < size && less(child + 1, child)) child++;  // right child is more urgent
            if (!less(child, k)) break;                           // already in the right place
            swap(k, child);
            k = child;
        }
    }

    /** True if the patient at i is more urgent than the patient at j. */
    private boolean less(int i, int j) {
        return Patient.BY_PRIORITY.compare(heap[i], heap[j]) < 0;
    }

    private void swap(int i, int j) {
        Patient t = heap[i];
        heap[i] = heap[j];
        heap[j] = t;
    }
}
