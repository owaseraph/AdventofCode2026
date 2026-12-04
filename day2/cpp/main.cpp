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
    int part;
    cout << "Which part do you want to solve? (1 or 2): ";
    cin >> part;
    while (part != 1 && part != 2) {
        cout << "Please enter 1 or 2: ";
        cin >> part;
    }

    ifstream fin("../input.txt");
    vector<char> letters;
    char letter;
    while (fin >> letter) {
        letters.push_back(letter);
    }
    long long result = 0;
    if (part == 1) {
        const string map_list = "roygbv";
        int curr_idx = 0;
        for(char c: letters){
            int next_idx = map_list.find(c);
            int dist = (next_idx - curr_idx +6) % 6;
            if(dist == 0){
                dist = 6;
            }
            result += dist;
            curr_idx = next_idx;
        }
    } else {
        const string map_list = "rvbgyo";
        unordered_map<char, int> freq = countFreq(letters);

        //printing to test
        /*for (const auto& [value, count] : freq) {
            cout << value << ": " << count << '\n';
        }*/
        int curr_idx = 0;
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
    }
    cout<<result;
    return 0;
}
