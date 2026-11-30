# Java OOP Fundamentals

**Three Java programs showing clean decomposition, defensive error handling and interface-based design:** a measurement-data processor, a file-backed thesaurus, and abstract data types that each have two interchangeable implementations.

`Java` · `object-oriented design` · `interfaces` · `file I/O` · `exception handling` · `refactoring`

## Highlights

- **Program to an interface:** `NumberSequence` and `Queue` each have an **array-based** and a **linked-node** implementation; the test program swaps between them by changing one line.
- **Refactoring:** the temperature processor is written once as one long block of code (`Temperatures1`), then refactored into small reusable methods (`Temperatures2`).
- **Defensive APIs:** invalid input and misuse throw `IllegalArgumentException` / `IllegalStateException` with clear messages.
- **File-backed data:** the synonym handler reads, edits, sorts (case-insensitive selection sort) and writes a text-based thesaurus.

## Projects

| Folder | Program | Key ideas |
|---|---|---|
| [abstract-data-types](abstract-data-types) | Number sequence and queue ADTs | Interfaces; array vs linked implementations |
| [synonym-handler](synonym-handler) | Thesaurus manager | File I/O, string parsing, exceptions, sorting |
| [temperature-statistics](temperature-statistics) | Weekly temperature statistics | 2D arrays; refactoring into methods |

## Getting started

```bash
cd abstract-data-types
javac *.java
java NumberSequenceTest      # expected output: NumberSequenceTestData.txt
java QueueTest
```

```bash
cd synonym-handler
javac *.java && java SynonymUser   # reads SynonymData1.txt, writes SynonymData2.txt
```

## Background

Built during **ID1018 Programming I** at KTH Royal Institute of Technology (autumn 2025). The starting templates, interfaces, test programs and data files (marked *Author: Fadil Galjic*) came from the course; the method implementations are my own.

---
*Raghav Vijay · BSc Information and Communication Technology, KTH · [github.com/raghav-vjay](https://github.com/raghav-vjay)*
