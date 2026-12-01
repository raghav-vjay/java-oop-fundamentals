# Java OOP Fundamentals

**Three small Java programs about writing code that's easy to change: clear methods, sensible errors, and interfaces that let you swap one implementation for another.**

These were my first serious Java projects. The ideas are basic, but they're the ones that matter in any larger codebase: break code into small methods, fail loudly on bad input, and depend on an interface rather than a specific class.

`Java` · `object-oriented design` · `interfaces` · `file I/O` · `exception handling` · `refactoring`

## The three projects

| Folder | Program | What it practises |
|---|---|---|
| [abstract-data-types](abstract-data-types) | A number sequence and a queue, each with an **array** and a **linked** implementation | Interfaces, encapsulation, two data layouts behind one API |
| [synonym-handler](synonym-handler) | A small thesaurus stored in a text file: look up, add, remove and sort synonyms | File I/O, string parsing, exceptions, sorting |
| [temperature-statistics](temperature-statistics) | Weekly min, max and average temperatures | 2D arrays and refactoring a long `main` into methods |

## 1 · Abstract data types: one interface, two implementations

`NumberSequence` defines *what* a sequence can do; `ArrayNumberSequence` and `LinkedNumberSequence` decide *how*:

```java
public interface NumberSequence {
    int length();
    double upperBound();
    double lowerBound();
    double numberAt(int position);
    int positionOf(double number);
    boolean isIncreasing();
    boolean isDecreasing();
    boolean contains(double number);
    void add(double number);
    void insert(int position, double number);
    void removeAt(int position);
    double[] asArray();
}
```

The test program only talks to the interface, so switching from an array to a linked list is a one-line change:

```java
sequence = new ArrayNumberSequence(realNumbers);
// sequence = new LinkedNumberSequence(realNumbers);
```

Both give the same output:

```console
$ java NumberSequenceTest
the sequence:
8.0, 2.0, 16.0, 5.0, 1.0, 12.0, 4.0

length: 7
one upper bound: 16.0
one lower bound: 1.0

number at position 3: 5.0
position of 8.0: 0

is increasing: false
is decreasing: false
contains 16.0: true

add 32.0:
8.0, 2.0, 16.0, 5.0, 1.0, 12.0, 4.0, 32.0
insert 0.0 at position 7:
8.0, 2.0, 16.0, 5.0, 1.0, 12.0, 4.0, 0.0, 32.0
remove at position 7:
8.0, 2.0, 16.0, 5.0, 1.0, 12.0, 4.0, 32.0
```

The `Queue` interface works the same way (`ArrayQueue` / `LinkedQueue`):

```console
$ java QueueTest
put elements in the queue
the queue: [B, A, D, C]
number of elements in the queue: 4

take one element from the queue: B
the queue: [A, D, C]

take all the elements from the queue: A D C
the queue: []
the queue is empty: true
```

Misuse is caught early, each time with a clear message: building a sequence from fewer than two numbers, removing below two numbers, using a position that doesn't exist, or taking from an empty queue.

## 2 · Synonym handler: a thesaurus in a text file

Each line of the data file is a word and its synonyms. The program reads the file into memory, edits it and writes the result back:

```text
merciful | gracious, kindly, compassionate, forgiving, charitable
powerful | mighty, vigorous, forceful, energetic
```

The demo looks up a word, adds a new word (`glowing`), removes one (`clever`), adds and removes synonyms, and finally sorts everything alphabetically, both the words and each word's synonyms:

```console
$ java SynonymUser
...
beautiful | appealing, charming, graceful, lovely, pretty
glowing | flaming, gleaming, luminous, vibrant
merciful | charitable, compassionate, forgiving, kindly
powerful | energetic, forceful, mighty, vigorous
```

Looking up a word that isn't there, removing a synonym a word doesn't have, or removing a word's last synonym all raise an exception instead of failing silently.

## 3 · Temperature statistics: refactoring

`Temperatures1` does everything in one long `main` method. `Temperatures2` does exactly the same job, split into small reusable methods (`read`, `print`, and one per statistic). Same output, much easier to read and change:

```console
$ java Temperatures2
number of weeks: 2
number of measurements per week: 4
temperatures - week 1:
3 5 4 2
temperatures - week 2:
8 9 6 7

the least, greatest and average temperatures - weekly
2.0 6.0
5.0 9.0
3.5 7.5

the least, greatest and average temperature - whole period
2.0
9.0
5.5
```

## Skills this project shows

| Skill | Where to look |
|---|---|
| **Designing against interfaces** | `NumberSequence` and `Queue`, each with two implementations |
| **Linked structures by hand** | `LinkedNumberSequence`, `LinkedQueue` (private `Node` classes) |
| **Defensive programming** | Input checks and exceptions in `abstract-data-types` and `synonym-handler` |
| **File I/O and parsing** | `SynonymHandler.readSynonymData` / `writeSynonymData` |
| **Refactoring** | `Temperatures1` → `Temperatures2` |

## Getting started

```bash
cd abstract-data-types
javac *.java
java NumberSequenceTest
java QueueTest
```

```bash
cd synonym-handler
javac *.java && java SynonymUser     # reads SynonymData1.txt, writes SynonymData2.txt
```

```bash
cd temperature-statistics
javac *.java && java Temperatures2   # then type the numbers when asked
```

## Background

I built these during **ID1018 Programming I** at KTH Royal Institute of Technology (autumn 2025). The starting templates, interfaces, test programs and data files (marked *Author: Fadil Galjic*) came from the course; the method implementations are mine.

---
*Raghav Vijay · BSc Information and Communication Technology, KTH · [github.com/raghav-vjay](https://github.com/raghav-vjay)*
