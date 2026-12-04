#include <fstream>
#include <iostream>
#include <unordered_map>
#include <vector>
#include <algorithm>
#include <utility>
using namespace std;
unordered_map<int, int> countFreq(const vector<int>& numbers) {
    unordered_map<int, int> freq;
    for (int n : numbers) {
        freq[n]++;
    }
    return freq;
}
int main() {
    ifstream fin("../input.txt");
    vector<int> numbers;
    int num;
    while (fin >> num) {
        numbers.push_back(num);
    }
    unordered_map<int, int> freq = countFreq(numbers);
    /*for (const auto& [value, count] : freq) {
        cout << value << ": " << count << '\n';
    }*/
    vector<pair<int, int>>sorted_freq(freq.begin(), freq.end());
    sort(sorted_freq.begin(), sorted_freq.end(), [](const auto& a, const auto& b){
        return b.second>a.second;
    });
    int result = 1;
    for(int i=0;i<=2;i++){
        result*=sorted_freq[i].first;
    }
    cout << result;
    return 0;
}
