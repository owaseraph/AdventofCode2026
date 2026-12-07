# Advent of Code 2026 — Day 6: Obscured Airfield

## Problem Summary

An unoriented $N \times N$ square grid of airfield lights is given as an adjacency list of wire connections (`u-v1,v2,...`).

* **Part 1:** Reconstruct the $N \times N$ grid topology and return the ID of the light at the exact center `(N // 2, N // 2)`.
* **Part 2:** Orient and scale/rotate the untangled grid onto the physical coordinate plane using three fixed anchor lights—`1 -> (47, 30)`, `2 -> (29, 59)`, and `3 -> (56, 35)`—and return the `X,Y` coordinates of light `2026`.

## Algorithm: Two-Corner BFS Reconstruction & 2D Affine Mapping

1. **Identify Adjacent Corner Anchors:**
   * Compute side length $N = \sqrt{|V|}$.
   * Select any degree-`2` vertex `c1` as top-left `(0, 0)`.
   * Walk along the outer perimeter (visiting unvisited neighbors with degree $\le 3$) until reaching the next degree-`2` vertex `c2`, anchoring it at top-right `(0, N - 1)`.

2. **Recover `(r, c)` Coordinates via Two BFS Runs:**
   * Run BFS from `c1` to get Manhattan distances $d_1[u] = r + c$, and from `c2` to get $d_2[u] = r + (N - 1 - c)$.
   * Solve for every node's grid cell in $O(1)$:
     $$r = \frac{d_1[u] + d_2[u] - (N - 1)}{2}, \qquad c = \frac{d_1[u] - d_2[u] + (N - 1)}{2}$$
   * **Part 1** reads `grid[N // 2][N // 2]`, which is invariant under any rotation or reflection of the square.

3. **Part 2 — Exact Integer 2D Affine Transformation (Cramer's Rule):**
   * Any rotation, reflection, uniform scaling, and translation maps `(r, c)` to `(X, Y)` linearly:
     $$X(r, c) = X_1 + a_x (r - r_1) + b_x (c - c_1), \qquad Y(r, c) = Y_1 + a_y (r - r_1) + b_y (c - c_1)$$
   * Using the relative grid offsets $(\Delta r_2, \Delta c_2)$ and $(\Delta r_3, \Delta c_3)$ of lights `2` and `3` from light `1`, Cramer's rule solves for the integer step vectors without floating-point arithmetic:
     $$\det = \Delta r_2 \Delta c_3 - \Delta r_3 \Delta c_2$$
     $$X = X_1 + \frac{(\Delta X_2 \Delta c_3 - \Delta X_3 \Delta c_2)\Delta r + (\Delta r_2 \Delta X_3 - \Delta r_3 \Delta X_2)\Delta c}{\det}$$
     (and analogously for $Y$).

## Complexity Analysis

Let $V = N^2$ be the total number of lights in the grid.

* **Time Complexity:** $O(V)$ — each vertex has at most 4 incident edges, so graph construction, perimeter traversal, two BFS runs, grid placement, and the $O(1)$ affine projection all run in linear time.
* **Space Complexity:** $O(V)$ to store the adjacency list, distance tables, and $N \times N$ grid.