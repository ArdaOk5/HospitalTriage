package tools;

import edu.princeton.cs.algs4.MinPQ;
import edu.princeton.cs.algs4.Queue;
import hospital.Hospital;
import hospital.Patient;
import hospital.PatientFile;
import hospital.PatientHeap;
import hospital.Report;

import java.io.IOException;
import java.util.Random;

/** Required comparison: priority queue vs. FIFO queue. */
public class Comparison {
    public static void main(String[] args) throws IOException {
        // Part 1: same patients, two policies
        Hospital hospital = new Hospital();
        hospital.load(PatientFile.read("data/patients.csv"));
        while (hospital.treatNext() != null) { }
        Report.print("PRIORITY QUEUE", hospital.treatedPatients());
        Report.print("FIFO QUEUE", treatInArrivalOrder(PatientFile.read("data/patients.csv")));

        // Part 2: time to insert N patients and remove all of them
        measure(100000);   // warm-up, result ignored
        System.out.println("\nInsert N + remove N, average of 5 runs (ms)");
        System.out.println("        N   Own heap  algs4 MinPQ  FIFO Queue");
        for (int n = 1000; n <= 1000000; n *= 10) {
            double[] ms = measure(n);
            System.out.printf("%9d  %9.2f  %11.2f  %10.2f%n", n, ms[0], ms[1], ms[2]);
        }
    }

    private static Queue<Patient> treatInArrivalOrder(Queue<Patient> line) {
        Queue<Patient> treated = new Queue<>();
        int clock = 0;
        while (!line.isEmpty()) {
            Patient p = line.dequeue();
            clock = Math.max(clock, p.arrival);
            p.treat(clock);
            treated.enqueue(p);
            clock += Hospital.TREATMENT_MINUTES;
        }
        return treated;
    }

    private static double[] measure(int n) {
        Random random = new Random(1);
        Patient[] patients = new Patient[n];
        for (int i = 0; i < n; i++) patients[i] = new Patient(i + 1, "P", 1 + random.nextInt(5), i);

        int runs = 5;
        double[] ms = new double[3];
        for (int r = 0; r < runs; r++) {
            long t0 = System.nanoTime();
            PatientHeap heap = new PatientHeap();
            for (Patient p : patients) heap.insert(p);
            while (!heap.isEmpty()) heap.removeMin();

            long t1 = System.nanoTime();
            MinPQ<Patient> pq = new MinPQ<>(Patient.BY_PRIORITY);
            for (Patient p : patients) pq.insert(p);
            while (!pq.isEmpty()) pq.delMin();

            long t2 = System.nanoTime();
            Queue<Patient> queue = new Queue<>();
            for (Patient p : patients) queue.enqueue(p);
            while (!queue.isEmpty()) queue.dequeue();
            long t3 = System.nanoTime();

            ms[0] += (t1 - t0) / 1e6 / runs;
            ms[1] += (t2 - t1) / 1e6 / runs;
            ms[2] += (t3 - t2) / 1e6 / runs;
        }
        return ms;
    }
}
