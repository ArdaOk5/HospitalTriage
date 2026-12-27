package hospital;

import java.io.IOException;
import java.util.Scanner;

/** Console menu. */
public class Main {
    private static final Scanner in = new Scanner(System.in);
    private static Hospital hospital = new Hospital();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- HOSPITAL (minute " + hospital.clock() + ") ---");
            System.out.println("1) Start a new shift from data/patients.csv");
            System.out.println("2) Register patient");
            System.out.println("3) Treat next patient");
            System.out.println("4) Show waiting list");
            System.out.println("5) Find patient by ID");
            System.out.println("6) Treat everyone and show report");
            System.out.println("0) Exit");
            System.out.print("Choice: ");
            if (!in.hasNextLine()) return;
            String choice = in.nextLine().trim();
            try {
                switch (choice) {
                    case "1": load(); break;
                    case "2": register(); break;
                    case "3": treatNext(); break;
                    case "4": showWaiting(); break;
                    case "5": find(); break;
                    case "6": finishShift(); break;
                    case "0": return;
                    default: System.out.println("Unknown choice");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number");
            } catch (IllegalArgumentException | IOException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void load() throws IOException {
        Hospital fresh = new Hospital();
        fresh.load(PatientFile.read("data/patients.csv"));
        hospital = fresh;
        System.out.println("New shift started");
    }

    private static void register() {
        int id = askNumber("ID: ");
        System.out.print("Name: ");
        String name = in.nextLine();
        int urgency = askNumber("Urgency (1 = critical ... 5 = non-urgent): ");
        hospital.register(id, name, urgency);
        System.out.println("Registered");
    }

    private static void treatNext() {
        Patient p = hospital.treatNext();
        System.out.println(p == null ? "No patients waiting" : "Treated: " + p);
    }

    private static void showWaiting() {
        Patient[] list = hospital.waitingList();
        if (list.length == 0) System.out.println("Waiting list is empty");
        for (Patient p : list) System.out.println(p);
    }

    private static void find() {
        Patient p = hospital.find(askNumber("ID: "));
        System.out.println(p == null ? "Patient not found" : p.toString());
    }

    private static void finishShift() {
        while (hospital.treatNext() != null) { }
        Report.print("END OF SHIFT REPORT", hospital.treatedPatients());
        System.out.println("\nLongest waits:");
        Patient[] list = hospital.longestWaits();
        for (int i = 0; i < Math.min(5, list.length); i++) System.out.println(list[i]);
    }

    private static int askNumber(String question) {
        System.out.print(question);
        return Integer.parseInt(in.nextLine().trim());
    }
}
