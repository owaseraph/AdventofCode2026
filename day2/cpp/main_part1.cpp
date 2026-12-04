#include <fstream>
#include <iostream>
#include <vector>
#include <algorithm>
using namespace std;
int main() {
    ifstream fin("../input.txt");
    vector<char> letters;
    char letter;
    while (fin >> letter) {
        letters.push_back(letter);
    }
    const string map_list = "roygbv";
    int curr_idx = 0;
    long long result = 0;
    for(char c: letters){
        int next_idx = map_list.find(c);
        int dist = (next_idx - curr_idx +6) % 6;
        if(dist == 0){
            dist = 6;
        }
        result += dist;
        curr_idx = next_idx;
    }
    cout<<result;
    return 0;
}