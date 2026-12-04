from pathlib import Path

def solve_part1(grid: list[str]) -> int:
    rows = len(grid)
    cols = len(grid[0]) if rows else 0

    masks = []
    for row in grid:
        mask = 0
        for c, ch in enumerate(row):
            if ch == "#":
                mask |= 1 << c
        masks.append(mask)

    total_squares = 0
    max_side = min(rows, cols)

    for r1 in range(rows):
        for d in range(1, min(rows - r1, max_side)):
            both = masks[r1] & masks[r1 + d]
            total_squares += (both & (both >> d)).bit_count()

    return total_squares


def solve_part2(grid: list[str]) -> int:
    trees = [
        (r, c)
        for r, row in enumerate(grid)
        for c, ch in enumerate(row)
        if ch == "#"
    ]
    tree_set = set(trees)
    count = 0

    for r1, c1 in trees:
        for r2, c2 in trees:
            if (r1, c1) == (r2, c2):
                continue

            dr = r2 - r1
            dc = c2 - c1

            p3 = (r2 - dc, c2 + dr)
            p4 = (r1 - dc, c1 + dr)

            if p3 in tree_set and p4 in tree_set:
                count += 1

    return count // 4


if __name__ == "__main__":
    part = input("Which part do you want to solve? (1 or 2): ").strip()
    while part not in ("1", "2"):
        part = input("Please enter 1 or 2: ").strip()

    input_path = Path(__file__).resolve().parent.parent / "input.txt"
    with open(input_path, "r") as f:
        grid = [line.strip() for line in f if line.strip()]

    print(solve_part1(grid) if part == "1" else solve_part2(grid))