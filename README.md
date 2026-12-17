# Java Programs - For training

Source code for every programming example in **Stage 1 / Topic 1 - Java Basics**.
Each session has its own topic-numbered package under **`com.bri8`**.

```
JavaProgramsICT/
├── src/
│   └── com/
│       └── bri8/
│           ├── topic1/
│           │   └── intro/       (Session 1 - 6 files)
│           ├── topic2/
│           │   └── oop/         (Session 2 - 10 files)
│           ├── topic3/
│           │   └── operators/   (Session 3 - 10 files)
│           ├── topic4/
│           │   └── programs/    (Session 4 - 11 files)
│           └── topic5/
│               └── arrays/      (Session 5 - 48 files in 8 sub-packages)
│                   ├── conditions/       (8)
│                   ├── switchternary/    (2)
│                   ├── whileloops/       (6)
│                   ├── forloops/         (5)
│                   ├── arraybasics/      (8)
│                   ├── arrayalgorithms/  (8)
│                   ├── arraymethods/     (5)
│                   └── matrix/           (6)
├── compile-all.ps1
└── run-demos.ps1
```

| Session | Package |
|---|---|
| 1 - Java Introduction | `com.bri8.topic1.intro` |
| 2 - Basic Programming Concepts | `com.bri8.topic2.oop` |
| 3 - Type Casting and Operators | `com.bri8.topic3.operators` |
| 4 - Simple Java Programs | `com.bri8.topic4.programs` |
| 5 - Control Structures, Arrays and Multidimensional Array | `com.bri8.topic5.arrays.<group>` (8 sub-packages) |

A separate STAGE 1 topic uses `com.bri8.topic4.exceptions` for the
**Topic 4 - Exception Handling** programs (see below). The existing
`com.bri8.topic4.programs` package belongs to Topic 1 / Session 4.

## Requirements

- **JDK 21** (tested with OpenJDK 21)
- Windows PowerShell (the helper scripts) or any terminal for the manual commands
- No JavaFX, no preview features and no external libraries are used
- The included Eclipse project settings also target Java 21

## Compile everything

```powershell
cd D:\project\sourceCode\JavaProgramsICT
.\compile-all.ps1
```

Or manually:

```powershell
javac --release 21 -d build (Get-ChildItem -Path src -Recurse -Filter *.java |
    Select-Object -ExpandProperty FullName)
```

If PowerShell blocks local scripts, run them through:

```powershell
powershell -NoProfile -ExecutionPolicy Bypass -File .\compile-all.ps1
powershell -NoProfile -ExecutionPolicy Bypass -File .\run-demos.ps1
```

All source files are split across the `com.bri8.topicN.*` packages and
compile with `--release 21` without errors or warnings.

## Run a program

```powershell
java -cp build com.bri8.topic1.intro.Welcome
java -cp build com.bri8.topic3.operators.DisplayTime
java -cp build com.bri8.topic2.oop.PracticeBeagleDog
```

Run every demo (sample input is supplied to the Scanner programs):

```powershell
.\run-demos.ps1
```

### Programs that read keyboard input

| Program | Sample input |
|---|---|
| `DisplayTime` | `500` |
| `TestBooleanOperators` | `12` |
| `ArrayInputDemo` | `1.5 2.5 3.5 4.5 5.5` |
| `MatrixInputDemo` | `1 2 3 4 5 6 7 8 9 10 11 12` |
| `PassTwoDimensionalArrayDemo` | `1 2 3 4 5 6 7 8 9 10 11 12` |

---

## Session 1 - Java Introduction

**Package:** `com.bri8.topic1.intro`

| Slide | Program / concept | File |
|---|---|---|
| 10 | First Java program: prints `Welcome to Java!` | `Welcome.java` |
| Notes | Static block runs before `main()` | `StaticBlockDemo.java` |
| Notes | Class with a static block but no `main()` (compiles, fails at run time **by design**) | `NoMainStaticBlockDemo.java` |
| Notes | Overloading `main()` | `OverloadMainDemo.java` |
| Notes | `static public void main(String[] x)` - modifier order and array name are flexible | `MainSignatureVariantsDemo.java` |
| Notes | `main(String... args)` entry point and command-line arguments | `VarArgsMainDemo.java` |

> The slide's JavaFX-based "no `main()` method" example is intentionally not
> implemented because this project uses standard JDK 21 only. The
> `NoMainStaticBlockDemo` example still shows that a static block runs before
> the JVM looks for `main()`.

Run `NoMainStaticBlockDemo` only to see the expected JVM error:

```powershell
java -cp build com.bri8.topic1.intro.NoMainStaticBlockDemo
# Error: Main method not found in class com.bri8.topic1.intro.NoMainStaticBlockDemo ...
```

## Session 2 - Basic Programming Concepts

**Package:** `com.bri8.topic2.oop`

| Slide | Program / concept | File |
|---|---|---|
| 5-7 | Abstraction with an abstract class | `AbstractionDemo.java` |
| 8-11 | Encapsulation: private fields + public methods | `EncapsulationDemo.java` |
| 12-14 | Inheritance with `extends` | `InheritanceDemo.java` |
| 15-19 | Polymorphism: overloading and overriding | `PolymorphismDemo.java` |
| 20-21 | Abstract class with abstract and concrete methods | `AbstractClassDemo.java` |
| 22-23 | Interfaces and multiple interface implementation | `InterfaceDemo.java` |
| 24-25 | `public`, `private`, `protected` and default access | `AccessModifiersDemo.java` |
| 26 (1) | Practice: overload `talk()` | `PracticeTalkOverload.java` |
| 26 (2) | Practice: `Test` interface with `talk()` and `walk()` | `PracticeTestInterface.java` |
| 26 (3) | Practice: `Beagle` extends `Dog`, prints `woof!` then `arf arf` | `PracticeBeagleDog.java` |

## Session 3 - Type Casting and Operators

**Package:** `com.bri8.topic3.operators`

| Slide | Program / concept | File |
|---|---|---|
| 3 | `DisplayTime.java` - seconds to minutes using `/` and `%` | `DisplayTime.java` |
| 4 | `Math.pow(a, b)` | `MathPowDemo.java` |
| 5 | Operator precedence | `OperatorPrecedenceDemo.java` |
| 6 | `+=`, `-=`, `*=`, `/=`, `%=` | `AugmentedAssignmentDemo.java` |
| 7 | `++` and `--` (prefix and postfix) | `IncrementDecrementDemo.java` |
| 9-10 | Widening, narrowing and explicit casts | `NumericTypeConversionDemo.java` |
| 11-12 | Boolean type and relational operators | `BooleanDataTypeDemo.java` |
| 14 | `TestBooleanOperators.java` - `&&`, `\|\|`, `^` | `TestBooleanOperators.java` |
| 15 | Casting between `char` and numeric types | `CharCastingDemo.java` |
| 16 | `char` arithmetic and Unicode values | `CharArithmeticDemo.java` |

## Session 4 - Simple Java Programs

**Package:** `com.bri8.topic4.programs`

| Slide | Program / concept | File |
|---|---|---|
| 2 | Create an object and call a method | `ObjectMethodDemo.java` |
| 3 | Declare and initialise variables | `VariableInitializationDemo.java` |
| 4 | Default values of instance fields | `DefaultValuesDemo.java` |
| 5 | Default values with access modifiers and `static` | `AccessModifierDefaultsDemo.java` |
| 6 | Scope of access modifiers (private access corrected with a getter) | `AccessModifierScopeDemo.java` |
| 7 | Call a method before its definition | `FunctionCallOrderDemo.java` |
| 8 | Method overloading | `MethodOverloadingDemo.java` |
| 9 | `main()` overloading | `MainMethodOverloadingDemo.java` |
| 10 | A `main()` method in every class of one file | `MultipleMainMethodsDemo.java` |
| 11 | Local variables cannot be `static` or `public` | `LocalVariableModifiersDemo.java` |
| 12 | Private method called through a public method | `PrivateMethodDemo.java` |

## Session 5 - Control Structures, Arrays and Multidimensional Arrays

**Base package:** `com.bri8.topic5.arrays` — code is split into 8 sub-packages of at most 8 programs each.

| Sub-package | Programs | Contents |
|---|---|---|
| `com.bri8.topic5.arrays.conditions` | 8 | `if`, `if-else`, boolean expressions, comparisons |
| `com.bri8.topic5.arrays.switchternary` | 2 | `switch` and the ternary operator |
| `com.bri8.topic5.arrays.whileloops` | 6 | `while`, `do-while`, infinite loop, `break`, `System.exit` |
| `com.bri8.topic5.arrays.forloops` | 5 | `for`, nested loops, empty `for`, short-circuit evaluation |
| `com.bri8.topic5.arrays.arraybasics` | 8 | declaring, creating, reading, filling and summing arrays |
| `com.bri8.topic5.arrays.arrayalgorithms` | 8 | largest/shuffle/shift/swap/reverse/copy/search |
| `com.bri8.topic5.arrays.arraymethods` | 5 | passing arrays, varargs, `java.util.Arrays` utilities |
| `com.bri8.topic5.arrays.matrix` | 6 | two-dimensional, ragged and three-dimensional arrays |

### 01 - Branching

**Packages:** `com.bri8.topic5.arrays.conditions`, `com.bri8.topic5.arrays.switchternary`

| Slide | Program / concept | File |
|---|---|---|
| 3-4 | `if-else` | `IfElseDemo.java` |
| 5 | Compound statements in a branch | `CompoundIfDemo.java` |
| 6 | `if` without `else` | `IfWithoutElseDemo.java` |
| 7 | Boolean expressions and relational operators | `BooleanExpressionsDemo.java` |
| 9-13 | `&&`, `\|\|`, `!`, `^` | `CompoundBooleanDemo.java` |
| 14-16 | Number, floating-point and String comparison | `ComparisonDemo.java` |
| 17-21 | Nested `if-else` | `NestedIfElseDemo.java` |
| 22 | Multi-branch `if-else-if` | `MultiBranchIfElseDemo.java` |
| 23-27 | `switch` with `char` | `SwitchStatementDemo.java` |
| 28 | Conditional / ternary operator | `TernaryOperatorDemo.java` |

### 02 - Loops

**Packages:** `com.bri8.topic5.arrays.whileloops`, `com.bri8.topic5.arrays.forloops`

| Slide | Program / concept | File |
|---|---|---|
| 30-32 | `while` loop | `WhileLoopDemo.java` |
| 33-34 | `do-while` loop | `DoWhileLoopDemo.java` |
| 36-37 | `for` loop | `ForLoopDemo.java` |
| 38 | Multiple initialisation and update expressions | `MultipleInitializationForDemo.java` |
| 35 | Infinite loop (with a safety `break`) | `InfiniteLoopDemo.java` |
| 40 | `break` and nested loops | `BreakStatementDemo.java` |
| 41 | `System.exit(0)` | `SystemExitDemo.java` |
| 42 | Nested loops: prime number check | `NestedLoopsPrimeDemo.java` |
| 43 | Empty `for` statement | `EmptyForStatementDemo.java` |
| 44 | Empty `while` statement (infinite-loop bug shown as a comment) | `EmptyWhileStatementDemo.java` |
| 45-46 | Short-circuit evaluation | `ShortCircuitEvaluationDemo.java` |

### 03 - Arrays

**Packages:** `com.bri8.topic5.arrays.arraybasics`, `com.bri8.topic5.arrays.arrayalgorithms`, `com.bri8.topic5.arrays.arraymethods`

| Slide | Program / concept | File |
|---|---|---|
| 47-48 | Declaring an array reference | `ArrayDeclarationDemo.java` |
| 49 | Creating an array and assigning elements | `ArrayCreationDemo.java` |
| 50 | Array size and default element values | `ArrayDefaultValuesDemo.java` |
| 51 | Accessing elements by index | `ArrayAccessDemo.java` |
| 52 | Filling an array from user input | `ArrayInputDemo.java` |
| 52 | Filling an array with random values | `ArrayRandomValuesDemo.java` |
| 53 | Displaying and summing elements | `ArrayDisplaySumDemo.java` |
| 54 | Largest element | `ArrayLargestElementDemo.java` |
| 55 | Smallest index of the largest element | `ArrayLargestIndexDemo.java` |
| 56 | Random shuffling | `ArrayShuffleDemo.java` |
| 56 | Shifting elements | `ArrayShiftDemo.java` |
| 57 | Enhanced `for` (for-each) loop | `ForEachLoopDemo.java` |
| 58-59 | Copying arrays: loop, `arraycopy`, `clone` | `ArrayCopyDemo.java` |
| 60 | Passing an array to a method | `PassArrayToMethodDemo.java` |
| 61 | Primitive value vs array reference | `PassByValueArrayDemo.java` |
| 62-63 | Swapping array elements | `SwapArrayDemo.java` |
| 64 | Returning an array from a method | `ReverseArrayDemo.java` |
| 65-66 | Variable-length argument lists | `VarArgsDemo.java` |
| 67 | `java.util.Arrays` sorting | `ArraysClassDemo.java` |
| 68 | Binary search | `BinarySearchDemo.java` |
| 69 | `equals`, `fill`, `toString` | `ArraysEqualsFillToStringDemo.java` |

### 04 - Two-Dimensional Arrays

**Package:** `com.bri8.topic5.arrays.matrix`

| Slide | Program / concept | File |
|---|---|---|
| 70, 74-77 | Create, fill, print, sum and sum by column | `TwoDimensionalArrayDemo.java` |
| 73 | Read a matrix from the keyboard | `MatrixInputDemo.java` |
| 78 | Random shuffling of a matrix | `MatrixShuffleDemo.java` |
| 71-72 | Ragged arrays | `RaggedArrayDemo.java` |
| 79 | Passing a two-dimensional array to methods | `PassTwoDimensionalArrayDemo.java` |
| 80 | Three-dimensional array | `ThreeDimensionalArrayDemo.java` |

---

## STAGE 1 / Topic 4 - Exception Handling

**Package:** `com.bri8.topic4.exceptions`
**Source PPTs:** `STAGE 1/Topic 4 - Exception Handling in Java` (Sessions 1-4)

| Session / slide | Program / concept | File |
|---|---|---|
| 1 / 4 | Unhandled division by zero (runtime error) | `DivisionByZeroDemo.java` |
| 1 / 5-7, 10-11; 2 / 2 | Exception hierarchy; checked vs. unchecked vs. `Error` | `ExceptionHierarchyDemo.java` |
| 1 / 8, 10 | `ArithmeticException`, `NullPointerException`, `ArrayIndexOutOfBoundsException` | `UncheckedExceptionsDemo.java` |
| 1 / 11-12 | Checked exceptions (`IOException`, `InterruptedException`) | `CheckedExceptionDemo.java` |
| 1 / 9 | `try`, `catch`, `throw`, `throws`, `finally` in one program | `ExceptionKeywordsDemo.java` |
| 2 / 6 | Single try and catch block (slide typos corrected) | `SingleTryCatchDemo.java` |
| 2 / 7 | Nested try blocks with an outer catch | `NestedTryBlockDemo.java` |
| 2 / 8 | Multiple catch blocks, specific before general | `MultipleCatchBlocksDemo.java` |
| 3 / 2-4 | Declaring (`throws`) and throwing (`throw`) exceptions | `ThrowThrowsDemo.java` |
| 3 / 5 | Rethrowing an exception after logging it | `RethrowExceptionDemo.java` |
| 3 / 6 | `finally` clause (runs even after a `return`) | `FinallyClauseDemo.java` |
| 3 / 7-8 | Custom unchecked exception `AgeException` | `AgeExceptionDemo.java` |
| 4 / 2-3 | try-with-resources with one `FileOutputStream` | `TryWithResourcesDemo.java` |
| 4 / 4-5 | try-with-resources with two resources | `TryWithResourcesMultipleDemo.java` |
| 4 / 6 | try-with-resources plus `finally` (closing order) | `TryWithResourcesFinallyDemo.java` |
| 4 / 9-10 | Custom checked exception `InvalidAgeException` (voting age) | `InvalidAgeExceptionDemo.java` |
| 4 / 11 | Simplest custom exception `MyCustomException` | `MyCustomExceptionDemo.java` |

Run one example with:

```powershell
java -cp build com.bri8.topic4.exceptions.DivisionByZeroDemo
```

The file-writing demos use a temporary file from `java.io.tmpdir`, so they do
not create files inside the project.

---

## Notes on corrections made to the slides

Some slides contain small typos or examples that do not compile. The source
code keeps the teaching intent while correcting the error:

1. **`TestBooleanOperators`** - the slide has `number + 20 " is divisible..."`;
   it is corrected to string concatenation.
2. **`SwitchStatementDemo`** - the slide declares `case 'D'` twice and also has
   a duplicate `'D'`/missing `'C'` branch. The switch is made valid.
3. **`AccessModifierScopeDemo`** - the slide reads `private` members from another
   class, which is a compile error. The illegal lines are commented out and a
   public getter demonstrates controlled access.
4. **`LocalVariableModifiersDemo`** - `static` and `public` local variables are
   illegal in Java. The invalid declarations are shown as comments.
5. **`EmptyForStatementDemo`** - the slide says the output is `1`; Java actually
   prints `11` because the loop variable ends at `11`. The program shows the
   real output and explains why.
6. **`EmptyWhileStatementDemo`** - the slide's empty `while` loop is infinite.
   The buggy block is commented out and a corrected loop is run.
7. **JavaFX example** - the slide's JavaFX "no main method" program is omitted.
   This project targets plain JDK 21 and does not use JavaFX.
