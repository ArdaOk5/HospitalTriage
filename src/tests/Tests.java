package tests;

import edu.princeton.cs.algs4.MinPQ;
import hospital.Hospital;
import hospital.Patient;
import hospital.PatientHeap;

import java.util.Random;

/** Simple tests without any extra library. */
public class Tests {
    private static int failed = 0;

    public static void main(String[] args) {
        run("1 urgent patient goes first", () -> {
            Hospital h = new Hospital();
            h.register(1, "Ana", 4);
            h.register(2, "Marko", 1);
            return h.treatNext().id == 2 && h.treatNext().id == 1;
        });
        run("2 same urgency: earlier arrival goes first", () -> {
            PatientHeap heap = new PatientHeap();
            heap.insert(new Patient(1, "Late", 2, 30));
            heap.insert(new Patient(2, "Early", 2, 5));
            return heap.removeMin().id == 2;
        });
        run("3 empty hospital returns null", () -> new Hospital().treatNext() == null);
        run("4 invalid urgency is rejected", () -> isRejected(() -> new Hospital().register(1, "Ana", 9)));
        run("5 duplicate ID is rejected", () -> {
            Hospital h = new Hospital();
            h.register(1, "Ana", 3);
            return isRejected(() -> h.register(1, "Marko", 2));
        });
        run("6 unknown ID is not found", () -> new Hospital().find(99) == null);
        for (int n : new int[]{10, 1000, 100000})
            run("7 own heap gives same order as algs4 MinPQ, N=" + n, () -> sameAsAlgs4(n));

        run("10 MaxPQ longest waits are sorted", () -> {
            Hospital h = new Hospital();
            h.register(1, "Ana", 1);
            h.register(2, "Marko", 2);
            h.register(3, "Elena", 3);
            while (h.treatNext() != null) { }
            Patient[] waits = h.longestWaits();
            return waits.length == 3 && waits[0].id == 3 && waits[0].waitingTime() == 20
                    && waits[1].id == 2 && waits[1].waitingTime() == 10
                    && waits[2].id == 1 && waits[2].waitingTime() == 0;
        });
        run("11 empty longest-wait report", () -> new Hospital().longestWaits().length == 0);

        System.out.println(failed == 0 ? "ALL TESTS PASSED" : failed + " TEST(S) FAILED");
    }

    private static boolean sameAsAlgs4(int n) {
        Random random = new Random(7);
        PatientHeap heap = new PatientHeap();
        MinPQ<Patient> pq = new MinPQ<>(Patient.BY_PRIORITY);
        for (int i = 1; i <= n; i++) {
            Patient p = new Patient(i, "P", 1 + random.nextInt(5), random.nextInt(500));
            heap.insert(p);
            pq.insert(p);
        }
        while (!pq.isEmpty()) if (heap.removeMin() != pq.delMin()) return false;
        return heap.isEmpty();
    }

    private interface Test { boolean passes(); }

    private static void run(String name, Test test) {
        boolean ok;
        try {
            ok = test.passes();
        } catch (RuntimeException e) {
            System.out.println("   " + e);
            ok = false;
        }
        System.out.println((ok ? "PASS  " : "FAIL  ") + name);
        if (!ok) failed++;
    }

    private static boolean isRejected(Runnable action) {
        try { action.run(); return false; }
        catch (IllegalArgumentException e) { return true; }
    }
}
