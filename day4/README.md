# Advent of Code 2026 — Day 4: Perilous Pier

## Problem Summary

Given barcode strings made of color letters and `?` wildcards, determine the minimum length $p$ of a repeating instruction sequence that reproduces each barcode (truncating extra characters once the target length is reached).

* **Part 1:** Compute the minimum repeating sequence length for each individual barcode line and return the sum across all lines.
* **Part 2:** Concatenate all barcode lines into a single continuous barcode and compute its minimum repeating sequence length.

## Algorithm: Modulo Remainder Buckets with Early Exit

When an instruction sequence $S$ of length $p$ repeats indefinitely, position $i$ of the printed barcode is determined by $S[i \bmod p]$. Consequently, all indices sharing the same remainder modulo $p$ (`offset`, `offset + p`, `offset + 2p`, ...) must share the same color.

1. **Test Candidate Periods in Ascending Order**
   Iterate $p$ from $1$ up to $N$ (the length of the barcode). Since we test from smallest to largest, the first valid $p$ found is guaranteed to be minimal (with $p = N$ always succeeding as an upper bound).

2. **Verify Remainder Buckets (`offset` from `0` to `p - 1`)**
   For a fixed period $p$ and starting `offset`:
   * Track `expected`, initialized to empty (`None` in Python, `'\0'` in C++ and Java).
   * Step through indices $i = \text{offset},\; \text{offset} + p,\; \text{offset} + 2p,\; \dots < N$.
   * Ignore `?` wildcards. When encountering a known color:
     * If `expected` is unset, assign it to this first known color.
     * If `expected` is already set and differs from the current character, mark period $p$ as invalid and immediately `break` out of both inner loops.

3. **Part 1 vs. Part 2 Aggregation**
   * **Part 1:** Apply `min_instructions` independently to each line and sum the results.
   * **Part 2:** Join all lines with `""` (`"".join(barcodes)` in Python, `+=` in C++, `String.join("", barcodes)` in Java) and run `min_instructions` once on the combined string.

## Complexity Analysis

Let $L$ be the length of a single barcode line, $M$ be the number of lines, and $N = M \cdot L$ be the total length of the concatenated barcode.

* **Part 1:**
  * **Time Complexity:** $O(M \cdot L^2)$ in the worst case (when a line consists entirely of identical letters or `?`, forcing checks up to $p = L$).
  * **Space Complexity:** $O(M \cdot L)$ to store the input lines, with $O(1)$ auxiliary working memory per check.
* **Part 2:**
  * **Time Complexity:** $O(N^2)$ worst case, though early-exit pruning on conflicting characters typically terminates candidate periods in $O(1)$–$O(p)$ steps.
  * **Space Complexity:** $O(N)$ to hold the concatenated barcode string, with $O(1)$ auxiliary working memory.