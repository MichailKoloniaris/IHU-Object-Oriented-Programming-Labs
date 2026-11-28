# Object-Oriented Programming Labs (Java)

Lab exercises for the 2nd-semester course **Αντικειμενοστρεφής Προγραμματισμός** (Object-Oriented Programming), Department of Information and Electronic Engineering, International Hellenic University (IHU).

Each lab has its own folder. Labs with more than one exercise have one sub-folder per exercise, each with its own `src/`.

| Lab | Topic | Code |
|-----|-------|------|
| [01](lab01-intro) | Introduction to classes | `ex1-student`, `ex2-employee` |
| [02](lab02-arrays) | Arrays | `ex1-arrays`, `ex2-employee-array` |
| [03](lab03-recursion) | Recursion | `src` |
| [04](lab04-search) | Searching | `src` |
| [05](lab05-sorting-1) | Sorting (part 1) | `src` |
| [06](lab06-sorting-2) | Sorting (part 2): quick sort by AM, merge sort by surname | `src` |
| [07](lab07-composition-inheritance) | Composition & inheritance: `Vehicle` composed of `SystimaDieythynsis` and `Mihani`; `Ypallilos` hierarchy (`Oromisthios`, `Misthotos`, `Proistamenos`) | `ex2-vehicle`, `ex3-employees` |
| [08](lab08-polymorphism-1) | Generalisation & polymorphism (1): abstract `Vehicle` with `Car` / `Truck` / `Motorcycle`, random fleet of N vehicles | `src` |
| [09](lab09-polymorphism-2) | Generalisation & polymorphism (2): abstract `Tilefono` with `Stathero` / `Kinitio` phones and call-cost simulation | `src` |
| [10](lab10-interfaces) | Interfaces & multiple inheritance: art gallery (`ProsPolisi`, `ProsMetafora`, `Asfalismeno`), `Pegasus` extends `Horse` implements `iBird` | `ex1-art-gallery`, `ex2-pegasus` |
| [11](lab11-exceptions-packages) | Exceptions (custom checked exceptions in `Employee`) & packages (`Computer`/`Traffic`, `ihu.*`) | `ex1-exceptions`, `ex2-networks`, `ex3-ihu-packages` |
| [12](lab12-inner-classes-generics) | Nested / inner / anonymous classes, generic `SetClass<T>` | `ex1-inner-classes`, `ex2-generics` |

The assignment briefs are course material and are not included in this repository.

Written with IntelliJ IDEA. To run an exercise, open its folder (the one that contains `src/`) as a project, or compile from the command line:

```
javac -encoding UTF-8 -d out src/*.java
java -cp out <MainClass>           # e.g. java -cp out Main 10   (lab 08: N = 10 vehicles, lab 09: N = 10 phones)
```
