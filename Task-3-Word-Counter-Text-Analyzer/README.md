# Word Counter & Text Corpus Analyzer Utility

## Project Overview

The Word Counter & Text Corpus Analyzer is a Java-based text analysis utility that reads text files and generates statistical reports.

It processes text documents, removes punctuation, converts text to lowercase, calculates word statistics, and identifies the most frequently occurring words using Java Collections.

## Features

- Reads text files using Java I/O.
- Removes punctuation and handles uppercase/lowercase text.
- Calculates total word count.
- Identifies the number of unique words.
- Calculates average sentence length.
- Uses HashMap to maintain word frequencies.
- Displays the top 10 most frequently occurring words.
- Sorts words by frequency in descending order.

## Technologies Used

- Java
- Java I/O (BufferedReader, FileReader)
- Java Collections Framework
- HashMap
- ArrayList
- Regular Expressions

## Project Structure

```text
WordCounterTextAnalyzer/
│
├── src/
│   └── WordAnalyzer.java
│
├── sample_article.txt
│
└── README.md
```

## How to Run

**Prerequisites:** JDK 17 or above.

1. Open the project folder in VS Code.
2. Open the terminal in the main project directory.
3. Compile the Java program:

```bash
javac src/WordAnalyzer.java
```

4. Execute the program:

```bash
java -cp src WordAnalyzer sample_article.txt
```

## Expected Output

The program generates a Word Analysis Report containing:

- Total Words
- Unique Words
- Average Sentence Length
- Top 10 Frequent Words with their frequencies

## Learning Outcomes

- Understanding Java file handling.
- Working with HashMap and ArrayList.
- Applying regular expressions for text cleaning.
- Performing word frequency analysis.
- Sorting collections using Comparator.
- Generating reports through console output.

## Project Information

**Project:** Task 3 – Word Counter & Text Corpus Analyzer Utility

**Organization:** Datheon

**Language:** Java
