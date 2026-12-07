from collections import defaultdict, deque
import math
from pathlib import Path

def parse_graph(lines: list[str])->dict[int, set[int]]:
    adj: dict[int, set[int]] = defaultdict(set)
    for line in lines:
        left, right = line.split("-")
        u = int(left)
        for token in right.split(","):
            v = int(token)
            adj[u].add(v)
            adj[v].add(u)
    return adj

def bfs_dist(adj: dict[int, set[int]], start: int) -> dict[int, int]:
    dist = {start: 0}
    q = deque([start])
    while q:
        u = q.popleft()
        for v in adj[u]:
            if v not in dist:
                dist[v] = dist[u]+1
                q.append(v)
    return dist

def untangle_grid(adj: dict[int, set[int]]) -> list[list[int]]:
    n = math.isqrt(len(adj))
    if n==1:
        return [[next(iter(adj))]]

    #any node with degree 2 is a corner
    c1 = next(u for u, nbrs in adj.items() if len(nbrs) == 2)

    # walk along an outer border(nodes of degree smaller than 3) to an adjacent corner to not get 0,0 and n-1,n-1
    prev = c1
    curr = next(iter(adj[c1]))
    while len(adj[curr])!=2:
        nxt = next(v for v in adj[curr] if v!=prev and len(adj[v])<=3)
        prev, curr = curr, nxt
    c2 = curr
    d1 = bfs_dist(adj, c1)
    d2 = bfs_dist(adj, c2)

    grid =[[0]*n for _ in range(n)]
    for u in adj:
        r=(d1[u] +d2[u]-(n-1))//2
        c=(d1[u] -d2[u]+(n-1))//2
        grid[r][c]=u
    return grid

def transform_coords(p1_rc: tuple[int,int], p1_xy: tuple[int, int],
                     p2_rc: tuple[int, int], p2_xy: tuple[int, int],
                     p3_rc: tuple[int, int], p3_xy: tuple[int, int],
                     target_rc: tuple[int, int]) -> tuple[int, int]:
    r1, c1 = p1_rc
    dr2, dc2 = p2_rc[0] - r1, p2_rc[1] - c1
    dr3, dc3 = p3_rc[0] - r1, p3_rc[1] - c1

    det = dr2 * dc3 - dr3 * dc2
    dr, dc = target_rc[0] - r1, target_rc[1] - c1

    def map_axis(v1: int, v2: int, v3: int) -> int:
        dv2, dv3 = v2 - v1, v3 - v1
        step_r = dv2 * dc3 - dv3 * dc2
        step_c = dr2 * dv3 - dr3 * dv2
        return v1 + (step_r * dr + step_c * dc) // det

    x = map_axis(p1_xy[0], p2_xy[0], p3_xy[0])
    y = map_axis(p1_xy[1], p2_xy[1], p3_xy[1])
    return x, y

def solve_part1(lines: list[str]) -> int:
    adj=parse_graph(lines)
    grid=untangle_grid(adj)
    mid = len(grid)//2
    return grid[mid][mid]



def solve_part2(lines: list[str]) -> str:
    adj = parse_graph(lines)
    grid = untangle_grid(adj)

    #index every light ID to its untangled (r, c) position
    pos = {
        light_id: (r, c)
        for r, row in enumerate(grid)
        for c, light_id in enumerate(row)
    }

    x, y = transform_coords(
        pos[1], (47, 30),
        pos[2], (29, 59),
        pos[3], (56, 35),
        pos[2026],
    )
    return f"{x},{y}"


if __name__ == "__main__":
    part = input("Which part do you want to solve? (1 or 2): ").strip()
    while part not in ("1", "2"):
        part = input("Please enter 1 or 2: ").strip()

    input_path = Path(__file__).resolve().parent.parent / "input.txt"
    with open(input_path, "r") as f:
        lines = f.read().split()

    print(solve_part1(lines) if part == "1" else solve_part2(lines))