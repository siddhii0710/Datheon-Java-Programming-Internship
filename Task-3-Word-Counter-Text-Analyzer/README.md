# Task 3: Word Counter & Text Corpus Analyzer Utility

## Project Overview
A Java-based text analysis utility that reads a text file and generates a statistical report based on its content.

## Features
- Reads text from an external `.txt` file.
- Converts text to lowercase.
- Removes punctuation.
- Calculates total word count.
- Identifies unique words.
- Calculates average sentence length.
- Displays the top 10 most frequently occurring words.

## Technologies Used
- Java
- Java I/O
- HashMap
- ArrayList
- HashSet
- Collections Framework

## Project Structure
```text
WordCounterTextAnalyzer/
├── WordAnalyzer.java
└── sample_article.txt
```

## How to Run

1. Compile the program:
   `javac WordAnalyzer.java`

2. Execute the program:
   `java WordAnalyzer`

Make sure `sample_article.txt` is in the same directory as the Java file.

## Sample Output
```text
===== WORD ANALYSIS REPORT =====
Total Words: 45
Unique Words: 40
Average Sentence Length: 11.25 words

===== TOP 10 FREQUENT WORDS =====
Word                 Frequency
and                  3
software             2
data                 2
modern               2
scalable             1
architectures        1
code                 1
developers           1
records              1
learning             1
```

## Task Information
Task 3 – Word Counter & Text Corpus Analyzer Utility  
Language: Java
