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