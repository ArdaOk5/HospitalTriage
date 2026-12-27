# Hospital Patient Priority Management System

**Student:** Arda Ok  
**Student ID:** 1010343  
**Course:** Data Structures  
**Project:** Project 5 - Hospital Patient Priority Management System

## About the Project

This is a simple hospital simulation written in Java. The program treats patients based on their urgency level. Level 1 is the most urgent, and level 5 is the least urgent. If two patients have the same urgency, the patient who arrived first is treated first.

The project uses a custom min-heap, queues, a hash table and sorting. It also uses algs4 MaxPQ to show the longest waiting times. The CSV file contains 120 simulated patients.

## Main Features

- Register a patient and set an urgency level.
- Treat the next patient.
- Show the waiting list.
- Find a patient by ID.
- Show a report of waiting times.
- Compare the priority queue with a FIFO queue.

## Requirements

- Java Development Kit (JDK 21 recommended).
- Princeton algs4 library. The ZIP file includes `lib/algs4.jar`.

If the JAR file is missing, download algs4 from [Princeton](https://algs4.cs.princeton.edu/code/) and put `algs4.jar` in the `lib` folder.

## How to Run

Open a terminal in the HospitalTriage project folder.

### macOS / Linux

```bash
mkdir -p out
javac -cp lib/algs4.jar -d out $(find src -name "*.java")
java -cp out:lib/algs4.jar hospital.Main
```

### Windows (PowerShell)

```powershell
New-Item -ItemType Directory -Force out
$sources = Get-ChildItem src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -cp "lib/algs4.jar" -d out $sources
java -cp "out;lib/algs4.jar" hospital.Main
```

In the menu, select **1** to load the CSV file. Select **6** to treat all patients and see the report. Select **0** to exit.

## Tests and Comparison

After compiling the project, run:

```bash
java -cp out:lib/algs4.jar tests.Tests
java -cp out:lib/algs4.jar tools.Comparison
```

On Windows, use `"out;lib/algs4.jar"` instead of `out:lib/algs4.jar`.

The tests check patient order, invalid urgency, duplicate IDs and other cases. All 11 tests passed in the test run, including the longest-wait report. The comparison program shows waiting times and execution times.

You can also run `tools.DataGenerator` with the same classpath to create the 120-patient CSV file again. This replaces the existing CSV file.

## GitHub

https://github.com/ArdaOk5/HospitalTriage
