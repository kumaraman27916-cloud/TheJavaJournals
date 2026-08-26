# Java --- Lesson 1: Java & Your First Program

> **My goal:** I am learning Java from scratch, so I want to understand
> what I am writing instead of blindly memorizing code.

------------------------------------------------------------------------

## 1. What is Java?

Java is a programming language that I can use to give instructions to a
computer.

There are many programming languages, such as:

-   Python
-   C
-   C++
-   Java
-   JavaScript

Java is especially known for the idea:

> **Write Once, Run Anywhere.**

I will understand why this works later in the lesson.

------------------------------------------------------------------------

## 2. Java vs C vs Python

I already know that different programming languages can perform similar
tasks with different syntax.

### Python

``` python
print("Hello World")
```

### C

``` c
#include <stdio.h>

int main() {
    printf("Hello World");
    return 0;
}
```

### Java

``` java
class Main {
    public static void main(String[] args) {
        System.out.println("Hello World");
    }
}
```

At first, Java looks like it has a lot of unnecessary stuff. I don't
need to memorize everything yet. I will understand each part step by
step.

------------------------------------------------------------------------

# 3. My First Java Program

Here is my first Java program:

``` java
class Main {
    public static void main(String[] args) {
        System.out.println("Hello World");
    }
}
```

I will break it down instead of trying to memorize it.

------------------------------------------------------------------------

## 4. `class Main`

``` java
class Main {
```

A **class** can be thought of as a container for my Java code.

For now, I can imagine:

``` text
Main
┌─────────────────────┐
│                     │
│    My Java code     │
│                     │
└─────────────────────┘
```

So:

``` java
class Main
```

means:

> Create a class named `Main`.

The `{ }` tell Java that everything inside them belongs to that class.

Example:

``` java
class Main {

    // My code goes here

}
```

------------------------------------------------------------------------

# 5. The `main()` Method

This line looks complicated:

``` java
public static void main(String[] args)
```

I should **not try to memorize every word yet**.

For now, I only need to understand its job.

The `main()` method is the **starting point** of my Java program.

I can think of a program like a movie. The computer needs to know:

> "Where should the movie start?"

Java starts executing my program from the `main()` method.

So:

``` java
main()
```

means:

> **This is where my program starts running.**

I will properly understand `public`, `static`, `void`, `String[]`, and
`args` later.

------------------------------------------------------------------------

# 6. `System.out.println()`

Inside `main()` I have:

``` java
System.out.println("Hello World");
```

This means:

> Print `"Hello World"` on the screen.

The output will be:

``` text
Hello World
```

I can roughly think of:

``` text
System . out . println
```

as:

-   `System` → Java's system-related functionality
-   `out` → output
-   `println` → print a line

So:

``` java
System.out.println("Hello");
```

means:

> Print `"Hello"` and move to the next line.

Example:

``` java
class Main {
    public static void main(String[] args) {

        System.out.println("Hello");
        System.out.println("Aman");
        System.out.println("Welcome to Java");

    }
}
```

Output:

``` text
Hello
Aman
Welcome to Java
```

------------------------------------------------------------------------

# 7. `print` vs `println`

Java also has:

``` java
System.out.print()
```

The difference is:

### `println`

``` java
System.out.println("Hello");
System.out.println("Aman");
```

Output:

``` text
Hello
Aman
```

`println` means:

> Print and then move to the next line.

### `print`

``` java
System.out.print("Hello");
System.out.print("Aman");
```

Output:

``` text
HelloAman
```

`print` does not automatically move to the next line.

------------------------------------------------------------------------

# 8. The Semicolon `;`

I will see the semicolon everywhere in Java:

``` java
System.out.println("Hello");
```

The `;` is called a **semicolon**.

I can think of it like a **full stop** in English.

For example:

> I am Aman.

In Java:

``` java
System.out.println("I am Aman");
```

The semicolon tells Java:

> "This instruction is finished."

So:

``` java
System.out.println("Hello");
System.out.println("World");
```

contains two separate instructions.

------------------------------------------------------------------------

# 9. Java is Case-Sensitive

This is very important.

Java treats uppercase and lowercase letters as different.

For example:

``` java
System.out.println("Hello");
```

is correct.

But:

``` java
system.out.println("Hello");
```

is wrong.

Similarly:

``` text
Main
```

and:

``` text
main
```

are different.

I should remember:

``` text
A ≠ a
```

in Java.

------------------------------------------------------------------------

# 10. Understanding the Whole Program

My complete program is:

``` java
class Main {

    public static void main(String[] args) {

        System.out.println("Hello World");

    }
}
```

I can think about it like this:

``` text
class Main
    ↓
My container

main()
    ↓
Starting point

System.out.println()
    ↓
Print something

"Hello World"
    ↓
The thing I want to print
```

So the computer roughly does:

``` text
Find Main
   ↓
Find main()
   ↓
Start executing
   ↓
System.out.println()
   ↓
Print "Hello World"
```

------------------------------------------------------------------------

# 11. How Does Java Actually Run?

Suppose I write:

``` java
class Main {
    public static void main(String[] args) {
        System.out.println("Hello");
    }
}
```

I save it as:

``` text
Main.java
```

Java doesn't directly execute the `.java` source code in the same way
that Python executes a `.py` file.

First, the **Java compiler** converts my source code into **bytecode**.

Conceptually:

``` text
Main.java
   ↓
Java Compiler
   ↓
Main.class
```

The `.class` file contains **bytecode**.

Then:

``` text
Main.class
   ↓
JVM
   ↓
Computer runs it
```

------------------------------------------------------------------------

# 12. What is JVM?

**JVM = Java Virtual Machine**

This is one of the most important concepts in Java.

Imagine I write Java code on Windows.

The Java compiler creates bytecode.

That bytecode isn't specifically written only for:

-   Windows
-   Linux
-   macOS

Instead, it is designed to run on the **JVM**.

So:

``` text
Java Code
    ↓
Compiler
    ↓
Bytecode
    ↓
JVM
    ↓
My Computer
```

This is one of the reasons Java can work across different operating
systems.

------------------------------------------------------------------------

# 13. JDK, JRE, and JVM

I will frequently hear these three terms.

## JVM

**Java Virtual Machine**

It actually runs the Java bytecode.

------------------------------------------------------------------------

## JRE

**Java Runtime Environment**

I can think of it as:

> "Everything I need to run Java programs."

It includes the JVM and the components needed at runtime.

------------------------------------------------------------------------

## JDK

**Java Development Kit**

I can think of it as:

> "Everything I need to develop Java programs."

It includes development tools such as the compiler along with the
runtime environment.

A simplified relationship is:

``` text
JDK
│
├── Development tools
│
└── JRE
     │
     └── JVM
```

The easiest way for me to remember this is:

> **JDK → Develop**\
> **JRE → Run**\
> **JVM → Execute**

I don't need to memorize every internal detail yet. It will become
clearer as I use Java.

------------------------------------------------------------------------

# 14. My First Mental Model

The most important flow from this lesson is:

``` text
          ME
           ↓
      Write Java code
           ↓
        .java
           ↓
       Compiler
           ↓
       Bytecode
           ↓
          JVM
           ↓
       Computer
```

This is the basic journey of my Java code.

------------------------------------------------------------------------

# 15. Quick Self-Test

Before moving on, I should test whether I actually understood the
lesson.

## Question 1

What will this print?

``` java
class Main {
    public static void main(String[] args) {
        System.out.println("Aman");
        System.out.println("Kumar");
    }
}
```

A)

``` text
AmanKumar
```

B)

``` text
Aman
Kumar
```

C)

``` text
Aman Kumar
```

------------------------------------------------------------------------

## Question 2

What is the purpose of `main()`?

A)  It prints things\
B)  It is the starting point of a Java program\
C)  It creates a class\
D)  It stores variables

------------------------------------------------------------------------

## Question 3

Which one is correct?

A)

``` java
system.out.println("Hello");
```

B)

``` java
System.out.println("Hello");
```

C)

``` java
System.Out.Println("Hello");
```

------------------------------------------------------------------------

## Question 4 --- My First Coding Challenge

I should write a Java program that prints:

``` text
My name is Aman
I am learning Java
Java is interesting
```

I should try writing it myself instead of copying the solution.

------------------------------------------------------------------------

# 16. What I Should Know After Lesson 1

By the end of this lesson, I should understand:

-   What Java is
-   What a class is
-   What `main()` does
-   What `System.out.println()` does
-   Difference between `print()` and `println()`
-   Why Java uses semicolons
-   That Java is case-sensitive
-   What bytecode is at a basic level
-   What the JVM does
-   Basic difference between JDK, JRE, and JVM
-   The basic journey of Java code from `.java` → compiler → bytecode →
    JVM → computer

**I should not worry about memorizing the entire
`public static void main(String[] args)` line yet. Understanding comes
first; memorization will happen naturally with practice.**
