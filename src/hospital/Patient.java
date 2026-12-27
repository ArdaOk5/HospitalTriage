package hospital;

import java.util.Comparator;

/** One patient. Urgency: 1 = critical ... 5 = non-urgent. Times are minutes from the start of the shift. */
public class Patient {
    /** Urgency first; if equal, the one who arrived earlier; if still equal, the smaller ID. */
    public static final Comparator<Patient> BY_PRIORITY =
            Comparator.comparingInt((Patient p) -> p.urgency)
                      .thenComparingInt(p -> p.arrival)
                      .thenComparingInt(p -> p.id);

    public final int id;
    public final String name;
    public final int urgency;
    public final int arrival;
    private int treatedAt = -1;   // -1 = not treated yet

    public Patient(int id, String name, int urgency, int arrival) {
        if (id <= 0) throw new IllegalArgumentException("ID must be positive");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Name cannot be empty");
        if (urgency < 1 || urgency > 5) throw new IllegalArgumentException("Urgency must be between 1 and 5");
        if (arrival < 0) throw new IllegalArgumentException("Arrival time cannot be negative");
        this.id = id;
        this.name = name.trim();
        this.urgency = urgency;
        this.arrival = arrival;
    }

    public void treat(int time) { treatedAt = time; }

    public boolean isTreated() { return treatedAt >= 0; }

    /** Minutes between arrival and treatment. */
    public int waitingTime() { return treatedAt - arrival; }

    @Override
    public String toString() {
        String status = isTreated() ? "TREATED (waited " + waitingTime() + " min)" : "NOT TREATED";
        return String.format("#%d %-10s urgency=%d arrival=%d %s", id, name, urgency, arrival, status);
    }
}
