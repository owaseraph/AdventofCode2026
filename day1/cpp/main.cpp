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
    int part;
    cout << "Which part do you want to solve? (1 or 2): ";
    cin >> part;
    while (part != 1 && part != 2) {
        cout << "Please enter 1 or 2: ";
        cin >> part;
    }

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
    if (part == 1) {
        sort(sorted_freq.begin(), sorted_freq.end(), [](const auto& a, const auto& b){
            return a.second>b.second;
        });
    } else {
        sort(sorted_freq.begin(), sorted_freq.end(), [](const auto& a, const auto& b){
            return b.second>a.second;
        });
    }
    int result = 1;
    for(int i=0;i<=2;i++){
        result*=sorted_freq[i].first;
    }
    cout << result;
    return 0;
}
