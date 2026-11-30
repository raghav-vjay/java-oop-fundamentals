# Programming I — Java

Three assignments that go from structured programming to object-oriented design built on interfaces.

| Course | Term | Type | Tools |
|---|---|---|---|
| ID1018 Programming I, KTH | Autumn 2025 | Individual | Java |

## Highlights

- **Refactoring:** `Temperatures1` is one long block of code; `Temperatures2` splits it into reusable methods.
- **Defensive code:** input is validated and invalid use throws `IllegalArgumentException` / `IllegalStateException`.
- **Program to an interface:** `NumberSequence` and `Queue` each have an array-based and a linked-node implementation, swapped by changing one line in the test program.

## Contents

| Folder | Assignment | What's implemented |
|---|---|---|
| [a1-temperatures](a1-temperatures) | A1 — Temperatures | Weekly and whole-period min / max / average over a 2D array; string-handling exercise |
| [a2-synonym-handler](a2-synonym-handler) | A2 — Synonym handler | Thesaurus stored in a text file: read/write, add/remove lines and synonyms, case-insensitive selection sort |
| [a3-abstract-data-types](a3-abstract-data-types) | A3 — Abstract data types | `ArrayNumberSequence`, `LinkedNumberSequence`, `ArrayQueue`, `LinkedQueue` |

## How to run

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

`Temperatures1` and `Temperatures2` read their input from the terminal; `TemperaturesData.txt` shows a sample session.

## Notes & credits

- The starting templates, interfaces, test programs and data files (marked *Author: Fadil Galjic*) were provided by the course. The method bodies are my implementations.

---
*Part of [Raghav Vijay's portfolio](https://github.com/raghav-vjay) · BSc Information and Communication Technology, KTH Royal Institute of Technology*
