#include <cmath>
#include <fstream>
#include <iostream>
#include <queue>
#include <sstream>
#include <string>
#include <unordered_map>
#include <unordered_set>
#include <utility>
#include <vector>

using namespace std;

using Graph = unordered_map<int, unordered_set<int>>;

Graph parseGraph(const vector<string>& lines) {
    Graph adj;
    for (const string& line : lines) {
        size_t dash = line.find('-');
        int u = stoi(line.substr(0, dash));
        stringstream ss(line.substr(dash + 1));
        string token;
        while (getline(ss, token, ',')) {
            int v = stoi(token);
            adj[u].insert(v);
            adj[v].insert(u);
        }
    }
    return adj;
}

unordered_map<int, int> bfsDistances(const Graph& adj, int start) {
    unordered_map<int, int> dist;
    dist[start] = 0;
    queue<int> q;
    q.push(start);

    while (!q.empty()) {
        int u = q.front();
        q.pop();
        int du = dist[u];
        for (int v : adj.at(u)) {
            if (dist.find(v) == dist.end()) {
                dist[v] = du + 1;
                q.push(v);
            }
        }
    }
    return dist;
}

vector<vector<int>> untangleGrid(const Graph& adj) {
    int total = static_cast<int>(adj.size());
    int n = static_cast<int>(round(sqrt(total)));
    if (n == 1) {
        return {{adj.begin()->first}};
    }

    int c1 = -1;
    for (const auto& [u, nbrs] : adj) {
        if (nbrs.size() == 2) {
            c1 = u;
            break;
        }
    }

    int prev = c1;
    int curr = *adj.at(c1).begin();
    while (adj.at(curr).size() != 2) {
        for (int v : adj.at(curr)) {
            if (v != prev && adj.at(v).size() <= 3) {
                prev = curr;
                curr = v;
                break;
            }
        }
    }
    int c2 = curr;

    auto d1 = bfsDistances(adj, c1);
    auto d2 = bfsDistances(adj, c2);

    vector<vector<int>> grid(n, vector<int>(n, 0));
    for (const auto& [u, _] : adj) {
        int r = (d1[u] + d2[u] - (n - 1)) / 2;
        int c = (d1[u] - d2[u] + (n - 1)) / 2;
        grid[r][c] = u;
    }
    return grid;
}

pair<long long, long long> transformCoords(
    pair<long long, long long> p1_rc, pair<long long, long long> p1_xy,
    pair<long long, long long> p2_rc, pair<long long, long long> p2_xy,
    pair<long long, long long> p3_rc, pair<long long, long long> p3_xy,
    pair<long long, long long> target_rc
) {
    long long r1 = p1_rc.first, c1 = p1_rc.second;
    long long dr2 = p2_rc.first - r1, dc2 = p2_rc.second - c1;
    long long dr3 = p3_rc.first - r1, dc3 = p3_rc.second - c1;

    long long det = dr2 * dc3 - dr3 * dc2;
    long long dr = target_rc.first - r1, dc = target_rc.second - c1;

    auto mapAxis = [&](long long v1, long long v2, long long v3) -> long long {
        long long dv2 = v2 - v1;
        long long dv3 = v3 - v1;
        long long step_r = dv2 * dc3 - dv3 * dc2;
        long long step_c = dr2 * dv3 - dr3 * dv2;
        return v1 + (step_r * dr + step_c * dc) / det;
    };

    long long x = mapAxis(p1_xy.first, p2_xy.first, p3_xy.first);
    long long y = mapAxis(p1_xy.second, p2_xy.second, p3_xy.second);
    return {x, y};
}

string solvePart1(const vector<string>& lines) {
    Graph adj = parseGraph(lines);
    auto grid = untangleGrid(adj);
    int mid = static_cast<int>(grid.size()) / 2;
    return to_string(grid[mid][mid]);
}

string solvePart2(const vector<string>& lines) {
    Graph adj = parseGraph(lines);
    auto grid = untangleGrid(adj);
    int n = static_cast<int>(grid.size());

    unordered_map<int, pair<long long, long long>> pos;
    for (int r = 0; r < n; ++r) {
        for (int c = 0; c < n; ++c) {
            pos[grid[r][c]] = {r, c};
        }
    }

    auto [x, y] = transformCoords(
        pos[1], {47, 30},
        pos[2], {29, 59},
        pos[3], {56, 35},
        pos[2026]
    );
    return to_string(x) + "," + to_string(y);
}

string solve(const vector<string>& lines, int part) {
    if (part == 1) {
        return solvePart1(lines);
    }
    return solvePart2(lines);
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

    vector<string> lines;
    string line;
    while (getline(fin, line)) {
        if (!line.empty() && line.back() == '\r') {
            line.pop_back();
        }
        if (!line.empty()) {
            lines.push_back(line);
        }
    }

    cout << solve(lines, part) << '\n';
    return 0;
}