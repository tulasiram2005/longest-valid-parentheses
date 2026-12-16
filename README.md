# Longest Valid Parentheses

Given a line of up to 30,000 parentheses, print the length of its longest contiguous, well-formed substring. An empty line gives 0.

| Input | Longest valid substring | Output |
| --- | --- | --- |
| `(()` | `()` | 2 |
| `)()())` | `()()` | 4 |
| Empty line | Empty string | 0 |

## Run with Java 17

```sh
javac -d out Main.java MainTest.java
echo ')()())' | java -cp out Main
java -cp out MainTest
```

The program reads one line without quotes. The example prints `4`.

## Why two scans work

Scan from left to right, counting opening and closing parentheses. Whenever closing parentheses outnumber opening ones, reset both counts. That unmatched closing parenthesis breaks the string into separate candidates. Whenever the counts match, the segment since the last reset is balanced, so record its length if it beats the current best.

Extra opening parentheses can hide a valid substring. For example, the counts never match when scanning `(()` from the left. Scanning from the right with the reset rule reversed finds the final `()`. Together the two scans cover both kinds of unmatched parentheses.

The solution takes **O(n) time** and **O(1) auxiliary space**.

The tests include the examples, inputs at the 30,000-character limit, and every parentheses string through length 14 checked against a brute-force implementation.
