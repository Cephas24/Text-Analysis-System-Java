# Text Analysis System – Java

A Java-based text analysis application designed to extract useful information, analyze word patterns, evaluate readability, and compare texts through a simple and interactive interface.

## 1. Project Context

This project was developed as part of a practical exercise in **Object-Oriented Programming (OOP) with Java**.

The main objective is to apply Java programming concepts to a concrete problem: analyzing textual data and extracting meaningful information from it.

Rather than simply processing strings, the application provides several analysis tools that allow users to explore the structure and content of a text.

The project also provides an opportunity to work with Java Collections, Maps, Sets, Streams, functional interfaces, and object-oriented design principles.

## 2. Project Objectives

The application aims to:

- Analyze the frequency and distribution of words.
- Identify the most frequent, least frequent, and longest words.
- Search for specific words.
- Filter words using prefixes and suffixes.
- Evaluate basic text readability.
- Detect contact information such as email addresses, URLs, and phone numbers.
- Compare two texts and estimate their similarity to identify potential plagiarism.

## 3. Features

### 3.1. Word Frequency Analysis

The application provides several tools for analyzing word occurrences:

- **Word Frequency:** Count how many times a specific word appears.
- **Most Frequent Word:** Identify the word with the highest occurrence count.
- **Least Frequent Word:** Identify the word with the lowest occurrence count.
- **Longest Word:** Find the word containing the greatest number of characters.
- **Prefix Search:** Find all words starting with a given prefix.
- **Suffix Search:** Find all words ending with a given suffix.

### 3.2. Readability Analysis

The application evaluates the readability of a text based on its average number of words per sentence.

It classifies the text into three levels:

- Easy readability
- Medium readability
- Hard readability

*Note: This is a basic heuristic, not a standardized readability score.*

### 3.3. Contact Information Detection

The application can identify potential contact information without relying on regular expressions.

Supported detections:

- Email addresses
- Website URLs
- Phone numbers

The detection process relies on string manipulation, character inspection, and conditional statements.

### 3.4. Text Similarity and Plagiarism Detection

The application compares two texts using the **Jaccard Similarity Coefficient**.

The algorithm:

1. Converts both texts to lowercase.
2. Removes punctuation and unnecessary characters.
3. Extracts unique words using `HashSet`.
4. Calculates the intersection of both word sets.
5. Calculates their union.
6. Computes the similarity percentage.

The formula is:

Jaccard Similarity = |A ∩ B| / |A ∪ B|

A similarity threshold is used to flag texts that may contain substantial lexical overlap.

**Important:** This feature estimates lexical similarity. It does not establish plagiarism, since it does not account for word order, paraphrasing, or semantic meaning.

## 4. Technologies and Concepts

### Programming Language
- Java

### Java Libraries
- `java.util`
- `HashMap`
- `HashSet`
- `Map`
- `Set`
- `Arrays`
- `List`
- `Scanner`
- Java Stream API

### Object-Oriented Programming Concepts

This project applies several OOP concepts:

- Classes and Objects
- Encapsulation
- Interfaces
- Method Overriding
- Composition
- Separation of Responsibilities

### Java Concepts Practiced

- Exception Handling
- Collections Framework
- Map and Set Interfaces
- Lambda Expressions
- Method References
- Streams API
- String Manipulation
- Functional Programming Concepts

## 5. Project Architecture

The project is organized into several classes, each responsible for a specific task.

src/
└── main/
    ├── java/
    │   └── com/
    │       └── analyzer/
    │           ├── Main.java
    │           │
    │           ├──Analyzer.java 
    │           │ 
    │           │
    │           ├── TextAnalyse.java
    │           │   
    │           │
    │           |
    │           ├── FrequencyAnalyzer.java
    │           ├── SimilarityAnalyzer.java
    │           |── ReadabilityAnalyzer.java
    │           │
    │           └──Detector.java
    │             
    │
    └── resources/

### Class Responsibilities

| Class | Responsibility |
|---|---|
| `Main` | Application entry point and user interaction |
| `Analyzer` | Coordinates the different analysis modules |
| `TextAnalyse` | Defines the text analysis contract |
| `FrequencyAnalyzer` | Handles word frequency and word searches |
| `SimilarityAnalyzer` | Compares two texts |
| `ReadabilityAnalyzer` | Evaluates text readability |
| `Detector` | Detects emails, URLs, and phone numbers |

The `Analyzer` class uses composition to coordinate the different analysis modules.

## 6. How to Run the Project

### Requirements

- Java JDK 17 or later
- JavaFX SDK (for the graphical interface)

### Compile the console version

Navigate to the project directory:

```bash
cd TextAnalysisSystem
```

Compile the Java files:

```bash
javac *.java
```

Run the application:

```bash
java Main
```

### Run the JavaFX version

If using the JavaFX graphical interface, configure the JavaFX SDK and compile with the appropriate module path:

```bash
javac --module-path "PATH_TO_JAVAFX/lib" --add-modules javafx.controls *.java
```

Run:

```bash
java --module-path "PATH_TO_JAVAFX/lib" --add-modules javafx.controls MainApp
```

## 7. Example

**Input text:**

```text
Java is powerful. Java is fast.
Java is widely used in software development.
```

**Possible analysis results:**

```text
Word Frequency:
java : 3
is : 3
powerful : 1
fast : 1
widely : 1
used : 1
in : 1
software : 1
development : 1

Most Frequent Word: java
Longest Word: development
```

## 8. Learning Outcomes

Through this project, I gained practical experience in:

- Designing modular Java applications.
- Applying object-oriented programming principles.
- Working with Java Collections and data structures.
- Processing and manipulating textual data.
- Using the Stream API for data processing.
- Implementing algorithms for text comparison.
- Separating application responsibilities into independent classes.
- Building an interactive Java application.

## 9. Future Improvements

Potential improvements include:

- More accurate readability algorithms.
- Advanced email, URL, and phone number validation.
- TF-IDF-based text similarity.
- Semantic similarity using NLP techniques.
- Exporting analysis results to TXT, CSV, or JSON.
- Text analysis history.
- A more advanced JavaFX dashboard with charts and statistics.

## 10. Project Status

The project is an educational Java application developed to strengthen practical skills in Object-Oriented Programming and text processing.

---

**Author:** Kayaba Jean Cephas SANDWIDI  
**Language:** Java  
**Project Type:** Object-Oriented Programming / Text Processing
