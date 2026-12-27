package hospital;

/** Prints number of patients, average wait and maximum wait for each urgency level. */
public class Report {
    public static void print(String title, Iterable<Patient> treated) {
        int[] count = new int[6], sum = new int[6], max = new int[6];   // index = urgency, 0 not used
        for (Patient p : treated) {
            count[p.urgency]++;
            sum[p.urgency] += p.waitingTime();
            max[p.urgency] = Math.max(max[p.urgency], p.waitingTime());
        }
        System.out.println("\n" + title);
        System.out.println("Urgency  Patients  Avg wait  Max wait");
        for (int u = 1; u <= 5; u++) {
            double avg = count[u] == 0 ? 0 : (double) sum[u] / count[u];
            System.out.printf("%7d  %8d  %8.1f  %8d%n", u, count[u], avg, max[u]);
        }
    }
}
