#include <fstream>
#include <iostream>
#include <string>
#include <vector>

using namespace std;

int min_instructions(const string&);
long long solvePart1(const vector<string>&);
long long solvePart2(const vector<string>&);
long long solve(const vector<string>&, int);

int main() {
    int part;
    cout << "Which part do you want to solve? (1 or 2): ";
    cin >> part;
    while (part != 1 && part != 2) {
        cout << "Please enter 1 or 2: ";
        cin >> part;
    }

    ifstream fin("../input.txt");
    if (!fin.is_open()) {
        cerr << "Error opening file\n";
        return 1;
    }

    vector<string> barcodes;
    string line;
    while (getline(fin, line)) {
        if (!line.empty() && line.back() == '\r') {
            line.pop_back();
        }
        if (!line.empty()) {
            barcodes.push_back(line);
        }
    }

    cout << solve(barcodes, part) << '\n';
    return 0;
}

long long solve(const vector<string>& barcodes, int part) {
    if (part == 1) {
        return solvePart1(barcodes);
    }
    return solvePart2(barcodes);
}

int min_instructions(const string& barcode) {
    int n = static_cast<int>(barcode.size());
    for (int p = 1; p <= n; ++p) {
        bool valid = true;
        for (int offset = 0; offset < p; ++offset) {
            char expected = '\0';
            for (int i = offset; i < n; i += p) {
                char ch = barcode[i];
                if (ch != '?') {
                    if (expected == '\0') {
                        expected = ch;
                    } else if (ch != expected) {
                        valid = false;
                        break;
                    }
                }
            }
            if (!valid) {
                break;
            }
        }
        if (valid) {
            return p;
        }
    }
    return n;
}

long long solvePart1(const vector<string>& barcodes) {
    long long total = 0;
    for (const string& barcode : barcodes) {
        total += min_instructions(barcode);
    }
    return total;
}

long long solvePart2(const vector<string>& barcodes) {
    string combined;
    for (const string& barcode : barcodes) {
        combined += barcode;
    }
    return min_instructions(combined);
}