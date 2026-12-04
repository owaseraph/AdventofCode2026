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
