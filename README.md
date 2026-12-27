## Requirements
Java 11 or newer. The algs4 library is included in `lib/algs4.jar`.

## Compile
```
javac -cp lib/algs4.jar -d out src/*/*.java
```

## Run
```
java -cp out:lib/algs4.jar hospital.Main
```

## Test and comparison
```
java -cp out:lib/algs4.jar tests.Tests
java -cp out:lib/algs4.jar tools.Comparison
```
On Windows, use `"out;lib/algs4.jar"` instead of `out:lib/algs4.jar`.

## Data
`data/patients.csv` has 120 simulated patients, created by `tools.DataGenerator`.
Sample output is in `results.txt`.

## Repository
https://github.com/ArdaOk5/HospitalTriage
