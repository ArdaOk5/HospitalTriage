package hospital;

import edu.princeton.cs.algs4.Queue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/** Reads patients from a CSV file: id,name,urgency,arrival (sorted by arrival). */
public class PatientFile {
    public static Queue<Patient> read(String file) throws IOException {
        Queue<Patient> patients = new Queue<>();
        int lastArrival = 0;
        for (String line : Files.readAllLines(Path.of(file))) {
            if (line.isBlank() || line.startsWith("id,")) continue;
            try {
                String[] f = line.split(",");
                if (f.length != 4) throw new IllegalArgumentException("expected 4 columns");
                Patient p = new Patient(Integer.parseInt(f[0].trim()), f[1],
                        Integer.parseInt(f[2].trim()), Integer.parseInt(f[3].trim()));
                if (p.arrival < lastArrival) throw new IllegalArgumentException("not sorted by arrival");
                lastArrival = p.arrival;
                patients.enqueue(p);
            } catch (IllegalArgumentException e) {   // also catches NumberFormatException
                System.out.println("Skipped line '" + line + "': " + e.getMessage());
            }
        }
        return patients;
    }
}
