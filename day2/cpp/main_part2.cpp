#include <fstream>
#include <iostream>
#include <unordered_map>
#include <vector>
#include <algorithm>
#include <utility>
using namespace std;
unordered_map<char, int> countFreq(const vector<char>& letters) {
    unordered_map<char, int> freq;
    for (char c : letters) {
        freq[c]++;
    }
    return freq;
}
int main() {
    ifstream fin("../input.txt");
    vector<char> letters;
    char letter;
    while (fin >> letter) {
        letters.push_back(letter);
    }
    const string map_list = "rvbgyo";
    unordered_map<char, int> freq = countFreq(letters);

    //printing to test
    /*for (const auto& [value, count] : freq) {
        cout << value << ": " << count << '\n';
    }*/
    int curr_idx = 0;
    long long result = 0;
    for(char l: map_list){
        if(freq[l]){
            int next_idx=map_list.find(l);
            if(curr_idx == next_idx){
                result+=6;
            }
            else{
                int dist = (curr_idx - next_idx +6) % 6;
                if(dist == 0){
                    dist = 6;
                }
                result += dist;
            }
            result+=(freq[l]-1)*6;
            curr_idx=next_idx;
        }   
    }
    cout<<result;
    return 0;
}