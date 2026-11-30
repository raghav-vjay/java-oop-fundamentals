# Programming I — Java

Three assignments from **ID1018 Programming I** at KTH Royal Institute of Technology (autumn 2025, grade **A**). They go from structured programming to object-oriented design built on interfaces.

| Assignment | Focus | Key ideas |
|---|---|---|
| [A1 — Temperatures](a1-temperatures) | Weekly and whole-period min / max / average over a 2D array | `Temperatures1` is one long block of code; `Temperatures2` refactors it into reusable methods (`read`, `print`, `min`, `max`, `sum`) |
| [A2 — Synonym handler](a2-synonym-handler) | A thesaurus stored in a text file | File I/O (`BufferedReader` / `PrintWriter`), string parsing, `IllegalArgumentException` / `IllegalStateException`, case-insensitive selection sort |
| [A3 — Abstract data types](a3-abstract-data-types) | `NumberSequence` and `Queue` interfaces | Two implementations of each interface (array-based and linked-node), swappable by changing one line in the test program |

## Run

```bash
cd a3-abstract-data-types
javac *.java
java NumberSequenceTest      # expected output: NumberSequenceTestData.txt
java QueueTest
```

```bash
cd a2-synonym-handler
javac *.java && java SynonymUser   # reads SynonymData1.txt, writes SynonymData2.txt
```

`Temperatures1`/`Temperatures2` read their input from the terminal (see `TemperaturesData.txt` for a sample session).

## Notes

- The starting templates, interfaces and test programs (marked *Author: Fadil Galjic*) were provided by the course. The method bodies are my implementations.

**Author:** Raghav Vijay — BSc Information and Communication Technology, KTH
