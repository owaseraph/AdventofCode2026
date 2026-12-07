from pathlib import Path

def min_instructions(barcode: str) -> int:
        n = len(barcode)
        for p in range(1,n+1):
            if all(len({ch for ch in barcode[offset::p] if ch != "?"}) <=1 
                for offset in range(p)):
                  return p

        return n

def solve_part1(barcodes: list[str]) -> int:
    return sum(min_instructions(barcode) for barcode in barcodes)

def solve_part2(barcodes: list[str]) -> int:
     return min_instructions("".join(barcodes))


if __name__ == "__main__":
    part = input("Which part do you want to solve? (1 or 2): ").strip()
    while part not in ("1", "2"):
        part = input("Please enter 1 or 2: ").strip()

    input_path = Path(__file__).resolve().parent.parent / "input.txt"
    with open(input_path, "r") as f:
        barcodes = [line.strip() for line in f if line.strip()]

    print(solve_part1(barcodes) if part == "1" else solve_part2(barcodes))