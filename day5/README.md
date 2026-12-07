# Advent of Code 2026 — Day 5: Rhythmic Factory

## Problem Summary

Starting from `0` on a programmable microwave display, pressing bracketed buttons transforms the displayed non-negative integer according to six rules:

* `[oct]`: Convert the number to octal digits and interpret those digits as a base-10 integer (`123` $\to$ `173`).
* `[bksp]`: Remove the rightmost digit via floor division by `10` (`26` $\to$ `2`, `2` $\to$ `0`).
* `[*A]`: Multiply the displayed value by $A$.
* `[/A]`: Integer floor-divide the displayed value by $A$.
* `[A->B]`: Replace every occurrence of substring $A$ with $B$ in the decimal representation, normalizing leading zeros.
* `[A]`: Replace `0` with $A$, or append the digits of $A$ to the right side of a non-zero number.

* **Part 1:** Sum every distinct number reachable in **at most 3** button presses.
* **Part 2:** With a 4-digit display safety limit (any press producing a value $> 9999$ is ignored), sum every distinct number reachable in **any number** of button presses.

## Algorithm: Bounded & Capped Breadth-First Search

1. **Pre-Decode Button Instructions:**
   Each token `[cmd]` is parsed once upfront into an operation tag (`OpType`) and integer/string operands so the BFS inner loop dispatches without repeated string slicing.

2. **Part 1 — 3-Layer Frontier BFS:**
   * Initialize `visited = {0}` and `frontier = {0}`.
   * Expand 3 discrete layers (`step = 0, 1, 2`). For each state in `frontier` and each button, compute `nxt = press_button(pos, btn)`.
   * Insert unseen states into `visited` (a hash set of 64-bit integers) and `next_frontier`, then sum `visited`.

3. **Part 2 — Unbounded BFS Over a Flat 4-Digit Lookup Table:**
   * Because the display cannot exceed `9999`, the entire reachable state space is bounded by $[0, 9999]$.
   * Replace the hash set with a flat boolean lookup array of size `10,000` (`std::array<bool, 10000>` in C++, `boolean[10000]` in Java), pruning any transition with `nxt > 9999` and expanding until `frontier` is empty.

## Complexity Analysis

Let $B$ be the number of buttons and $V$ be the number of reachable states ($V \le B^3 + 1$ in Part 1; $V \le 10{,}000$ in Part 2).

* **Part 1:**
  * **Time Complexity:** $O(B \cdot V)$ transitions across 3 layers.
  * **Space Complexity:** $O(V)$ to store `visited` and `frontier`.
* **Part 2:**
  * **Time Complexity:** $O(10{,}000 \cdot B)$ worst-case state transitions with $O(1)$ array membership checks.
  * **Space Complexity:** $O(10{,}000)$ fixed memory footprint.