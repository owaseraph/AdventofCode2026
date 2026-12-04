# Advent of Code 2026 — Day 1

## Problem Summary

Read a list of integers from `input.txt`, determine the three most/least frequently occurring numbers, and output their product.

---

## Algorithm

1. **Parse Input**
   Read all whitespace- and newline-separated integers from `input.txt` into a dynamic list/vector.

2. **Count Frequencies (Hash Map)**
   Iterate through the parsed numbers and record each value's occurrence count in a hash map (`number -> count`). Hash table lookups and updates run in `O(1)` average time per element.

3. **Sort by Frequency**
   Copy the `(number, count)` pairs out of the hash map into a contiguous list/vector and sort them in descending/ascending order by `count`.

4. **Compute the Product**
   Multiply the numbers (`key`) of the top `min(3, k)` entries—where `k` is the number of unique integers—using a 64-bit integer accumulator to prevent overflow.

---

## Complexity Analysis

* **Time Complexity:** `O(n + k log k)`
  * `O(n)` to read `n` integers from `input.txt` and populate the frequency map.
  * `O(k log k)` to sort the `k` unique `(number, count)` pairs (`k <= n`).
* **Space Complexity:** `O(k)`
  * Stores at most `k` unique entries in the hash map and sortable list (or `O(n)` if all input numbers are stored in memory prior to counting).

---