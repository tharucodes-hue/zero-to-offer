# 15. Bit Manipulation and Math

**Priority:** P2

## What the Pattern Is

Bit manipulation operates directly on binary representations (`&`, `|`, `^`, `~`, `<<`, `>>`, `>>>`) for O(1)-space state tracking and constant-time tricks. Math for DSA covers modular arithmetic, GCD/LCM (Euclidean algorithm), Sieve of Eratosthenes, and binary exponentiation.

## When to Use It

- Finding a unique element via XOR (`x ^ x = 0`, `x ^ 0 = x`), checking power of two (`n & (n - 1) == 0`), or counting set bits.
- Enumerating subsets with bitmasks when `n <= 20`.
- Fast powers (`x^n` in O(log n)), prime counting (Sieve), or digit/overflow math.

## Standard Template in Java

```java
// Binary exponentiation (handle Integer.MIN_VALUE safely with long)
double fastPow(double x, long n) {
    if (n < 0) {
        x = 1.0 / x;
        n = -n;
    }
    double res = 1.0;
    while (n > 0) {
        if ((n & 1) == 1) res *= x;
        x *= x;
        n >>= 1;
    }
    return res;
}
```

## Common Mistakes

- Negating `Integer.MIN_VALUE` in `int` (`-Integer.MIN_VALUE` overflows back to `Integer.MIN_VALUE`); widen to `long` first.
- Using signed right shift `>>` instead of unsigned `>>>` when shifting negative 32-bit integers.
- Operator precedence bugs: `&` and `^` have lower precedence than `==`, so always write `(n & 1) == 1`.

## 3 Interview Tips

1. Remember Java's `int` is 32-bit signed two's complement; use `>>>` when treating bits as unsigned.
2. Check for integer overflow before multiplying or reversing digits (`res > Integer.MAX_VALUE / 10`).
3. Know the Sieve of Eratosthenes complexity `O(n log log n)` and why the inner loop starts at `i * i`.
