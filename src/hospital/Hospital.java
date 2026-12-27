package hospital;

import edu.princeton.cs.algs4.MergeX;
import edu.princeton.cs.algs4.MaxPQ;
import edu.princeton.cs.algs4.Queue;
import edu.princeton.cs.algs4.SeparateChainingHashST;

import java.util.Comparator;

/** Simulated emergency department with one doctor. */
public class Hospital {
    public static final int TREATMENT_MINUTES = 10;

    private final SeparateChainingHashST<Integer, Patient> byId = new SeparateChainingHashST<>();   // lookup by ID
    private final Queue<Patient> expected = new Queue<>();          // from the file, not arrived yet
    private final PatientHeap waiting = new PatientHeap();          // waiting list
    private final Queue<Patient> treated = new Queue<>();           // log of treated patients
    private int clock = 0;

    public int clock() { return clock; }

    /** Register a patient who arrives right now. */
    public void register(int id, String name, int urgency) {
        Patient p = new Patient(id, name, urgency, clock);
        saveId(p);
        waiting.insert(p);
    }

    /** Load patients sorted by arrival time; each one joins the waiting list when the clock reaches it. */
    public void load(Iterable<Patient> patients) {
        for (Patient p : patients) {
            saveId(p);
            expected.enqueue(p);
        }
        admitArrivals();
    }

    /** Treat the most urgent waiting patient. Returns null if nobody is left. */
    public Patient treatNext() {
        admitArrivals();
        if (waiting.isEmpty()) {
            if (expected.isEmpty()) return null;
            clock = expected.peek().arrival;   // doctor is free until the next arrival
            admitArrivals();
        }
        Patient p = waiting.removeMin();
        p.treat(clock);
        treated.enqueue(p);
        clock += TREATMENT_MINUTES;
        admitArrivals();
        return p;
    }

    /** Returns null if the ID is unknown. */
    public Patient find(int id) { return byId.get(id); }

    /** Waiting patients, most urgent first. */
    public Patient[] waitingList() {
        Patient[] list = waiting.toArray();
        MergeX.sort(list, Patient.BY_PRIORITY);
        return list;
    }

    /** Treated patients, longest wait first, using algs4 MaxPQ. */
    public Patient[] longestWaits() {
        // Larger waiting times come first. For a tie, use the smaller ID.
        Comparator<Patient> byWait = Comparator.comparingInt(Patient::waitingTime)
                .thenComparing(Comparator.comparingInt((Patient p) -> p.id).reversed());
        MaxPQ<Patient> longest = new MaxPQ<>(byWait);
        for (Patient p : treated) longest.insert(p);

        Patient[] list = new Patient[treated.size()];
        for (int i = 0; i < list.length; i++) list[i] = longest.delMax();
        return list;
    }

    public Iterable<Patient> treatedPatients() { return treated; }

    private void saveId(Patient p) {
        if (byId.contains(p.id)) throw new IllegalArgumentException("ID already exists: " + p.id);
        byId.put(p.id, p);
    }

    private void admitArrivals() {
        while (!expected.isEmpty() && expected.peek().arrival <= clock) waiting.insert(expected.dequeue());
    }
}
