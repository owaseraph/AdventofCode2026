# Advent of Code 2026 — Day 3: Foggy Forest

## Problem Summary

Given a 2D map of `.` (clearings) and `#` (trees), count the total number of squares formed by four `#` trees as their corners.

* **Part 1:** Count only **axis-aligned** squares whose sides run strictly horizontally and vertically along the grid.
* **Part 2:** Count **all** squares at any orientation (both axis-aligned and tilted/diagonal squares).

## Algorithms

### Part 1: Row-Wise Bitmask Intersection

Instead of slicing submatrices or checking four individual cells per candidate square, encode each row as a bitmask where bit `c` is `1` for `#` and `0` for `.`.

1. **Row Encoding**
   Convert each of the `R` rows into a bitmask (`int` in Python, `std::bitset<512>` in C++, `java.util.BitSet` in Java).
2. **Vertical Alignment (`masks[r1] & masks[r1 + d]`)**
   For every top row `r1` and side length `d` (`1 <= d < min(R - r1, min(R, C))`), compute `both = masks[r1] & masks[r1 + d]`. Surviving `1` bits mark columns `c` where both the top and bottom rows contain a tree.
3. **Horizontal Alignment (`both & (both >> d)`)**
   Right-shifting `both` by `d` aligns column `c + d` directly over column `c`. Intersecting `both & (both >> d)` leaves a `1` bit only where all four corners `(r1, c)`, `(r1, c + d)`, `(r1 + d, c)`, and `(r1 + d, c + d)` are `#`.
4. **Population Count**
   Count the set bits (`.bit_count()` in Python, `.count()` in C++, `.cardinality()` in Java) and add to the total.

### Part 2: 90-Degree Vector Rotation

Tilted squares do not align with row bitmasks, so we switch from grid scanning to coordinate geometry over the `N` tree positions.

1. **Extract Tree Coordinates**
   Collect all `#` cells into a list of `(r, c)` coordinates.
2. **Project Remaining Corners via Vector Rotation**
   For every ordered pair of distinct trees $P_1 = (r_1, c_1)$ and $P_2 = (r_2, c_2)$, compute the edge vector $(\Delta r, \Delta c) = (r_2 - r_1, c_2 - c_1)$. Rotating this vector $90^\circ$ yields the perpendicular vector $(-\Delta c, \Delta r)$, which gives the exact coordinates of the two remaining corners:
   $$P_3 = (r_2 - \Delta c,\; c_2 + \Delta r)$$
   $$P_4 = (r_1 - \Delta c,\; c_1 + \Delta r)$$
3. **Verify & Deduplicate**
   Check in $O(1)$ time whether both $P_3$ and $P_4$ contain trees (using a `set` in Python or bounds-checked direct grid indexing in C++ and Java). Because each valid square has 4 directed edges around its perimeter, divide the final count by `4`.

## Complexity Analysis

Let $R$ be the number of rows, $C$ the number of columns, and $N$ the number of `#` trees ($N \le R \cdot C$).

* **Part 1:**
  * **Time Complexity:** $O(R \cdot \min(R, C) \cdot \lceil C / w \rceil)$, where $w$ is the machine word size (64 bits).
  * **Space Complexity:** $O(R \cdot \lceil C / w \rceil)$ to store the row bitmasks.
* **Part 2:**
  * **Time Complexity:** $O(N^2)$ to test all ordered pairs of trees with $O(1)$ corner lookups.
  * **Space Complexity:** $O(N)$ to store the tree coordinate list (plus $O(N)$ for the lookup set in Python, or $O(1)$ auxiliary space using direct grid indexing in C++ and Java).

## Language Implementations

| Component | Python (`python/main.py`) | C++ (`cpp/main.cpp`) | Java (`java/Main.java`) |
| :--- | :--- | :--- | :--- |
| **Row Bitmask** | Arbitrary-precision `int` | `std::bitset<512>` | `java.util.BitSet` |
| **Right Shift by `d`** | `both >> d` | `both >> d` | `both.get(d, cols)` |
| **Popcount** | `.bit_count()` | `.count()` | `.cardinality()` |
| **Part 2 Corner Lookup** | `tuple in set` (`O(1)`) | Bounds-checked `grid[r][c]` | Bounds-checked `grid.get(r).charAt(c)` |
| **Accumulator** | `int` | `long long` | `long` |

## How to Run

From inside the `day3/` directory (with `input.txt` located in `day3/`):

```bash
# Python
python python/main.py

# C++
g++ -std=c++17 -O2 cpp/main.cpp -o cpp/main && ./cpp/main

# Java
javac java/Main.java && java -cp java Main
```