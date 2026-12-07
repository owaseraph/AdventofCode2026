#include <array>
#include <fstream>
#include <iostream>
#include <string>
#include <unordered_set>
#include <vector>

using namespace std;

enum class OpType {
    OCT,
    BKSP,
    MUL,
    DIV,
    REPLACE,
    APPEND
};

struct Button {
    OpType op;
    long long arg = 0;
    string old_str;
    string new_str;
};

Button parseButton(const string& raw) {
    string cmd = raw.substr(1, raw.size() - 2);
    if (cmd == "oct") {
        return {OpType::OCT};
    }
    if (cmd == "bksp") {
        return {OpType::BKSP};
    }
    if (cmd[0] == '*') {
        return {OpType::MUL, stoll(cmd.substr(1))};
    }
    if (cmd[0] == '/') {
        return {OpType::DIV, stoll(cmd.substr(1))};
    }
    size_t arrow = cmd.find("->");
    if (arrow != string::npos) {
        return {OpType::REPLACE, 0, cmd.substr(0, arrow), cmd.substr(arrow + 2)};
    }
    return {OpType::APPEND, stoll(cmd), "", cmd};
}

long long toOctalAsDecimal(long long val) {
    if (val == 0) {
        return 0;
    }
    long long res = 0;
    long long place = 1;
    while (val > 0) {
        res += (val % 8) * place;
        val /= 8;
        place *= 10;
    }
    return res;
}

long long pressButton(long long val, const Button& btn) {
    switch (btn.op) {
        case OpType::OCT:
            return toOctalAsDecimal(val);
        case OpType::BKSP:
            return val / 10;
        case OpType::MUL:
            return val * btn.arg;
        case OpType::DIV:
            return val / btn.arg;
        case OpType::REPLACE: {
            string s = to_string(val);
            size_t pos = 0;
            while ((pos = s.find(btn.old_str, pos)) != string::npos) {
                s.replace(pos, btn.old_str.size(), btn.new_str);
                pos += btn.new_str.size();
            }
            return stoll(s);
        }
        case OpType::APPEND:
            if (val == 0) {
                return btn.arg;
            }
            return stoll(to_string(val) + btn.new_str);
    }
    return val;
}

long long solvePart1(const vector<Button>& buttons) {
    unordered_set<long long> visited = {0};
    vector<long long> frontier = {0};

    for (int step = 0; step < 3; ++step) {
        vector<long long> next_frontier;
        for (long long pos : frontier) {
            for (const Button& btn : buttons) {
                long long nxt = pressButton(pos, btn);
                if (visited.insert(nxt).second) {
                    next_frontier.push_back(nxt);
                }
            }
        }
        frontier = move(next_frontier);
    }

    long long total = 0;
    for (long long v : visited) {
        total += v;
    }
    return total;
}

long long solvePart2(const vector<Button>& buttons) {
    array<bool, 10000> visited{};
    visited[0] = true;
    vector<int> frontier = {0};

    while (!frontier.empty()) {
        vector<int> next_frontier;
        for (int pos : frontier) {
            for (const Button& btn : buttons) {
                long long nxt = pressButton(pos, btn);
                if (nxt >= 0 && nxt <= 9999 && !visited[nxt]) {
                    visited[nxt] = true;
                    next_frontier.push_back(static_cast<int>(nxt));
                }
            }
        }
        frontier = move(next_frontier);
    }

    long long total = 0;
    for (int v = 0; v < 10000; ++v) {
        if (visited[v]) {
            total += v;
        }
    }
    return total;
}

long long solve(const vector<Button>& buttons, int part) {
    if (part == 1) {
        return solvePart1(buttons);
    }
    return solvePart2(buttons);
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
    if (!fin.is_open()) {
        cerr << "Error opening file\n";
        return 1;
    }

    vector<Button> buttons;
    string token;
    while (fin >> token) {
        buttons.push_back(parseButton(token));
    }

    cout << solve(buttons, part) << '\n';
    return 0;
}