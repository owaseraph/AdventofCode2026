#include <fstream>
#include <iostream>
#include <string>
#include <vector>
#include <bitset>
using namespace std;
long long solve(const vector<string>&,int);
long long solvePart1(const vector<string>&);
long long solvePart2(const vector<string>&);
int main(){
    int part;
    cout << "Which part do you want to solve? (1 or 2): ";
    cin >> part;
    while (part != 1 && part != 2) {
        cout << "Please enter 1 or 2: ";
        cin >> part;
    }
    ifstream fin("../input.txt");
    if(!fin.is_open()){
        cout << "Error opening file\n";
        return 1;
    }
    vector<string>grid;
    string line;
    while(getline(fin,line)){
        if(!line.empty()&&line.back()=='\r'){
            line.pop_back();
        }
        if(!line.empty()){
            grid.push_back(line);
        }
    }
    cout<<solve(grid,part);
}

long long solve(const vector<string>& grid, int part){
    if(part == 1){
        return solvePart1(grid);
    }
    else{
        return solvePart2(grid);
    }
}

long long solvePart1(const vector<string>& grid){
    int rows = static_cast<int>(grid.size());
    int cols = rows>0 ? static_cast<int>(grid[0].size()) : 0;

    //convert each row into a bitmask to not get overflow
    vector<bitset<512>> masks(rows);

    for(int r = 0;r<rows;r++){
        for(int c=0;c<cols;c++){
            if(grid[r][c]=='#'){
                masks[r].set(c);
            }
        }
    }

    long long total_squares = 0;
    int maxside = min(rows,cols);
    for(int r1 = 0;r1<rows;r1++){
        for(int d=1;d<min(rows-r1,maxside);d++){
            bitset<512> both = masks[r1] & masks[r1+d];
            total_squares+=(both & (both>>d)).count();
        }
    }
    return total_squares;
}

long long solvePart2(const vector<string>& grid){
    int rows = static_cast<int>(grid.size());
    int cols = rows>0 ? static_cast<int>(grid[0].size()) : 0;

    //collect all '#' coordinates
    vector<pair<int,int>> trees;
    for(int r = 0;r<rows;r++){
        for(int c=0;c<cols;c++){
            if(grid[r][c]=='#'){
                trees.emplace_back(r,c);
            }
        }
    }

    auto isTree = [&](int r, int c) -> bool {
        return r >= 0 && r < rows && c >= 0 && c < cols && grid[r][c] == '#';
    };

    long long count = 0;
    int n = static_cast<int>(trees.size());

    for(int i=0;i<n;i++){
        auto[r1,c1] = trees[i];
        for(int j=0;j<n;j++){
            if(i==j){
                continue;
            }
            auto[r2,c2] = trees[j];
            int dr = r2-r1;
            int dc = c2-c1;

            int r3 = r2-dc, c3=c2+dr;
            int r4 = r1-dc, c4=c1+dr;

            if(isTree(r3,c3) && isTree(r4,c4)){
                count++;
            }
        }
    }
    return count/4;
}