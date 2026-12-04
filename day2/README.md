# Advent of Code 2026 — Day 2

## Problem Summary

A robot follows a sequence of color instructions (`r`, `o`, `y`, `g`, `b`, `v`) along a repeating 6-waypoint track (`roygbvroygbv...`), starting on a red (`r`) waypoint. Each instruction moves the robot forward to the next waypoint of that color (moving `6` steps if already standing on that color).

* **Part 1:** Calculate the total distance traveled when following the input instructions in their original order.
* **Part 2:** Rearrange the input instructions so the robot always takes the longest possible next step, and calculate the resulting total distance.

---

## Algorithms

### Part 1: Circular Track Simulation (Modular Arithmetic)

1. **Map Colors to Track Indices**
   Assign each color its 0-based position along the repeating cycle: `r: 0, o: 1, y: 2, g: 3, b: 4, v: 5`.

2. **Compute Forward Wrap-Around Distance**
   Initialize `curr_idx = 0` (the starting red waypoint). For each instruction color at `next_idx`, compute the forward step distance using modular arithmetic:
   * Python: `dist = (next_idx - curr_idx) % 6`
   * C++ / Java: `dist = (next_idx - curr_idx + 6) % 6` (adding `6` prevents negative remainders)
   * If `dist == 0` (the robot is already on that color), set `dist = 6`.

3. **Accumulate & Advance**
   Add `dist` to the running total and update `curr_idx = next_idx`.

---

### Part 2: Greedy Frequency Grouping

1. **Count Color Frequencies**
   Scan the input string once and count how many times each of the 6 colors appears (`color -> count`).

2. **Exhaust Identical Colors Together**
   Repeating the same color moves the robot `6` steps—strictly greater than any transition between two different colors (`1` to `5`). Therefore, whenever a color is visited, all `count` copies should be used consecutively, contributing `(count - 1) * 6` bonus distance after the initial arrival.

3. **Traverse Unique Colors in Reverse Cycle Order**
   Starting from `r` (`curr_idx = 0`), walking backward around the track (`r -> v -> b -> g -> y -> o`) always selects the available color at the maximum forward distance (`5`, or skipping missing colors cleanly). Iterate through `"rvbgyo"`:
   * If `count > 0`, compute the forward jump from `curr_idx` to `next_idx` (using `(curr_idx - next_idx + 6) % 6` in the reversed `"rvbgyo"` string, with `0` mapped to `6`).
   * Add `dist + (count - 1) * 6` to the total and update `curr_idx = next_idx`.

---

## Complexity Analysis

* **Part 1:**
  * **Time Complexity:** `O(n)` — processes each of the `n` instructions in constant time (`O(1)` lookup on a fixed 6-character string).
  * **Space Complexity:** `O(n)` to store the input characters (or `O(1)` if streamed character-by-character).
* **Part 2:**
  * **Time Complexity:** `O(n)` — `O(n)` to count frequencies plus a constant `6`-iteration loop over `"rvbgyo"`.
  * **Space Complexity:** `O(1)` auxiliary space for the frequency map (at most `6` keys).