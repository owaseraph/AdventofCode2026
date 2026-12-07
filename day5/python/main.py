from pathlib import Path


def press_button(val: int, raw_btn: str) -> int:
    cmd = raw_btn[1:-1]  # strip '[' and ']'

    if cmd == "oct":
        return int(format(val, "o"))
    elif cmd == "bksp":
        return val // 10
    elif cmd.startswith("*"):
        return val * int(cmd[1:])
    elif cmd.startswith("/"):
        return val // int(cmd[1:])
    elif "->" in cmd:
        old, new = cmd.split("->")
        return int(str(val).replace(old, new))
    elif cmd.isdigit():
        return int(cmd) if val == 0 else int(f"{val}{cmd}")

    return val


def reachable_buttons(buttons: list[str], max_presses: int | None = None, max_val: int | None = None,) -> set[int]:
    visited = {0}
    frontier = {0}
    steps = 0

    while frontier and (max_presses is None or steps < max_presses):
        next_frontier = set()
        for pos in frontier:
            for btn in buttons:
                nxt = press_button(pos, btn)
                if (max_val is None or nxt <= max_val) and nxt not in visited:
                    visited.add(nxt)
                    next_frontier.add(nxt)
        frontier = next_frontier
        steps += 1

    return visited


def solve_part1(buttons: list[str]) -> int:
    return sum(reachable_buttons(buttons, max_presses=3))


def solve_part2(buttons: list[str]) -> int:
    return sum(reachable_buttons(buttons, max_val=9999))


if __name__ == "__main__":
    part = input("Which part do you want to solve? (1 or 2): ").strip()
    while part not in ("1", "2"):
        part = input("Please enter 1 or 2: ").strip()

    input_path = Path(__file__).resolve().parent.parent / "input.txt"
    with open(input_path, "r") as f:
        buttons = f.read().split()

    print(solve_part1(buttons) if part == "1" else solve_part2(buttons))