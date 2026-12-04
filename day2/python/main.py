part = input("Which part do you want to solve? (1 or 2): ").strip()
while part not in ("1", "2"):
    part = input("Please enter 1 or 2: ").strip()

if part == "1":
    f = open('../input.txt', 'r')
    letters = list(f.read().strip())
    map_list = ['r','o','y','g','b','v']
    result = 0
    result += map_list.index(letters[0])
    for i in range(1, len(letters)):
        if(letters[i-1] == letters[i]):
            var = 6
        else:
            var = (map_list.index(letters[i])-map_list.index(letters[i-1]))%6
        result += var
    print(result)
else:
    def countFreq(l):
        d = dict()
        for i in l:
            if i in d:
                d[i] += 1
            else:
                d[i] = 1
        return d

    f = open('../input.txt', 'r')
    letters = list(f.read().strip())
    map_list = ['r','v','b','g','y','o']
    result = 0
    curr_idx = 0
    freq = countFreq(letters)
    for color in map_list:
        if color in freq:
            next_idx=map_list.index(color)
            count = freq[color]
            if next_idx == curr_idx:
                result += 6
            else:
                result += (curr_idx-next_idx)%6
            result+= (count-1)*6
            curr_idx = next_idx
    print(result)
