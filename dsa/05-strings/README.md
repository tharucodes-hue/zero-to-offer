# 05. Strings

**Priority:** P1

## What the Pattern Is

In Java, `String` is immutable, so repeated concatenation inside loops creates O(n^2) work. String problems combine `StringBuilder`, character frequency arrays, two pointers (expand-around-center for palindromes), and stack-based parsing.

## When to Use It

- Building, reversing, or transforming text (`StringBuilder`).
- Checking palindromes, substrings, or pattern matching.
- Parsing structured expressions, numbers (`atoi`), or nested brackets (`3[a2[c]]`).

## Standard Template in Java

```java
// Expand around center for palindromic substrings
private int expand(String s, int left, int right) {
    while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
        left--;
        right++;
    }
    return right - left - 1;
}
```

## Common Mistakes

- Using `==` instead of `.equals()` to compare `String` contents in Java.
- Concatenating with `+` inside a loop instead of `StringBuilder`.
- Missing edge cases in parsing: leading/trailing spaces, multiple spaces, overflow, signs.

## 3 Interview Tips

1. Clarify the character set (ASCII, lowercase letters, Unicode) before choosing `int[26]`, `int[128]`, or `HashMap`.
2. Remember to account for the string output size in space complexity.
3. For palindrome substring problems, expand-around-center gives O(n^2) time and O(1) space without DP tables.
