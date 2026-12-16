# Longest Valid Parentheses

Given a string of up to 30,000 opening and closing parentheses, return the length of the longest **contiguous** substring in which every pair is correctly matched and nested.

## Sample inputs and outputs

| Example | Input | Output | Longest valid substring |
| --- | --- | ---: | --- |
| 1 | `"(()"` | 2 | `()` |
| 2 | `")()())"` | 4 | `()()` |
| 3 | `""` | 0 | Empty string |

## Algorithm analysis and implementation

I analysed the brute-force and stack approaches and implemented an optimised **two-pass balance scan** in [Main.java](Main.java). It uses a few integer counters and only scans backward when the remaining part could contain a longer match.

| Approach | Worst-case time | Auxiliary space |
| --- | --- | --- |
| Try every start and track the balance | O(n²) | O(1) |
| Stack of unmatched indices | O(n) | O(n) |
| **Two-pass balance scan (implemented)** | **O(n)** | **O(1)** |

### How the scan works

1. Start with `best = 0` and `balance = 0`. Read from left to right. Add 1 for `(` and subtract 1 for `)`.
2. If the balance becomes negative, the current `)` has no match. Reset the balance and move `start` past it. Stop if the remaining length cannot beat `best`.
3. When the balance reaches zero, every opening parenthesis since `start` has a match. Update `best` with `i + 1 - start`. Keep `start` in place so adjacent groups can form a longer answer.
4. Track the start of the unresolved tail in `suffix`. Move it past each balanced segment or unmatched closing parenthesis. The tail can contribute at most `n - suffix - balance` characters, twice its number of closing parentheses. Return `best` if that bound cannot improve it.
5. Otherwise, scan the tail from right to left, skipping its first unmatched `(`. Count `)` as +1 and `(` as −1. Reset at an unmatched `(`. Whenever the balance is zero, compare the length `end - i` with `best`, where `end` is the exclusive right boundary.

**Why this works.** A valid substring has equal counts and never closes a pair before it opens. The forward scan enforces that rule by resetting at unmatched closing parentheses. Extra opening parentheses can hide a valid substring, as in `(()`. The reverse scan treats those extra openings as boundaries and finds the balanced groups between them.

Each character is visited at most twice. The algorithm uses constant extra space because it works directly with indices into the input string.

## Dry runs for the three samples

All indices are zero-based. The balance sequences below show the value after each character, including any reset.

### 1. Input `"(()"` → output `2`

- Forward balances are `1, 2, 1`. The first opening parenthesis keeps the balance above zero.
- The reverse scan reads `)` at index 2, then `(` at index 1. The balance goes from 1 to 0.
- The substring `()` spans indices 1–2. Its length is `3 - 1 = 2`.

### 2. Input `")()())"` → output `4`

| Index | Character | Balance | Best | Action |
| ---: | :---: | ---: | ---: | --- |
| 0 | `)` | 0 | 0 | Reset and set `start = 1`. |
| 1 | `(` | 1 | 0 | Open a pair. |
| 2 | `)` | 0 | 2 | Match `()`. |
| 3 | `(` | 1 | 2 | Keep the same start. |
| 4 | `)` | 0 | 4 | Match `()()` across indices 1–4. |
| 5 | `)` | 0 | 4 | Reset and stop. No characters remain. |

### 3. Input `""` → output `0`

The forward loop reads no characters. The remaining length is zero, so the method returns the initial value of `best`.

## Two more worked examples

### Easy — adjacent and nested pairs

**Input** `"()(())"` · **Output** `6`

| Index | Character | Balance | Best |
| ---: | :---: | ---: | ---: |
| 0 | `(` | 1 | 0 |
| 1 | `)` | 0 | 2 |
| 2 | `(` | 1 | 2 |
| 3 | `(` | 2 | 2 |
| 4 | `)` | 1 | 2 |
| 5 | `)` | 0 | 6 |

The first pair closes at index 1. Keeping `start = 0` lets the next group `(())` extend the match to all six characters. No reverse scan is needed.

### Hard — a longer match hidden by an extra opening parenthesis

**Input** `"()((())()"` · **Output** `6`

```text
Index       0 1 2 3 4 5 6 7 8
Input       ( ) ( ( ( ) ) ( )
Balance     1 0 1 2 3 2 1 2 1
Best        0 2 2 2 2 2 2 2 2
```

The forward scan finds `()` at indices 0–1. The unmatched `(` at index 2 hides the longer match. With `n = 9`, `suffix = 2` and `balance = 1`, the tail can still contribute `9 - 2 - 1 = 6` characters. Since 6 exceeds 2, scan backward from index 8 to index 3.

| Index | Character | Reverse balance | Best | Match when balanced |
| ---: | :---: | ---: | ---: | --- |
| 8 | `)` | 1 | 2 | |
| 7 | `(` | 0 | 2 | `()` |
| 6 | `)` | 1 | 2 | |
| 5 | `)` | 2 | 2 | |
| 4 | `(` | 1 | 2 | |
| 3 | `(` | 0 | 6 | `(())()` |

The longest valid substring is `(())()` at indices 3–8. Its length is `9 - 3 = 6`. The earlier pair cannot be joined to it because index 2 is unmatched.

## Run with Java 17

Enter one line without quotation marks. For the empty string, press Enter on a blank line.

```sh
javac -d out Main.java MainTest.java
echo ')()())' | java -cp out Main
# 4
java -cp out MainTest
# All tests passed.
```

[MainTest.java](MainTest.java) covers the five examples above, early exits and 30,000-character inputs. It also compares the optimised method with a brute-force reference on all 131,071 strings of lengths 0 through 16.
