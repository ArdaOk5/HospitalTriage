package tools;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Random;

/** Creates data/patients.csv with 120 simulated patients. The fixed seed gives the same file every time. */
public class DataGenerator {
    public static void main(String[] args) throws IOException {
        Random random = new Random(42);
        String[] names = {"Ana", "Marko", "Elena", "Ivan", "Sara", "Arben", "Lina", "Emir", "Mila", "Deniz"};
        int arrival = 0;
        try (PrintWriter out = new PrintWriter("data/patients.csv")) {
            out.println("id,name,urgency,arrival");
            for (int id = 1; id <= 120; id++) {
                out.println(id + "," + names[random.nextInt(names.length)] + ","
                        + (1 + random.nextInt(5)) + "," + arrival);
                arrival += random.nextInt(16);   // next patient comes 0-15 minutes later
            }
        }
        System.out.println("Created data/patients.csv");
    }
}
