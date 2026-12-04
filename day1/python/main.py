part = input("Which part do you want to solve? (1 or 2): ").strip()
while part not in ("1", "2"):
    part = input("Please enter 1 or 2: ").strip()

def countFreq(l):
    d = dict()
    for i in l:
        if i in d:
            d[i] += 1
        else:
            d[i] = 1
    return d

with open("../input.txt") as f:
    numbers = [int(line.strip()) for line in f if line.strip()]

freq = countFreq(numbers)
sorted_freq = sorted(freq.items(), key=lambda x: x[1], reverse=(part == "1"))
result = 1
for num,count in sorted_freq[:3]:
    result*=num

print(result)
