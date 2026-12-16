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

## How it works

The forward scan adds one for each `(` and subtracts one for each `)`. A negative balance means that a closing parenthesis has no match. No valid substring can cross it, so the next candidate starts just after it. Each time the balance returns to zero, the whole candidate is valid.

The scan also remembers where the last balanced segment ended. Any remaining tail starts with an unmatched opening parenthesis. In `()(()())(`, the first eight characters are already balanced. In `(()`, the first opening parenthesis hides a valid pair, which a reverse scan finds.

### Avoiding unnecessary work

- After a reset, stop if the remaining characters cannot beat the longest match.
- Subtract the excess opening parentheses from the tail length. This gives twice the number of available closing parentheses, an upper bound on any valid match in the tail.
- If that bound beats the current best, scan backward only inside the tail, skipping its first unmatched opening parenthesis. The same balance rule applies with the roles of the parentheses reversed.

The algorithm takes **O(n) time** and **O(1) auxiliary space**. It uses indices into the input string and allocates no substrings or stacks. A balanced input needs one scan. Some inputs still need nearly two.

## Tests

`MainTest.java` covers the examples, early exits, nested and adjacent pairs, and the 30,000-character limit. It also compares the solution with a brute-force reference for all 131,071 strings of length 0 through 16.
