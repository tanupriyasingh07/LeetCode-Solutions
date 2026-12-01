class Solution {
public:
    void bfs(vector<vector<int>>& grid, queue<pair<int,int>>& q, int& ans, int& fresh) {

        while(!q.empty() && fresh > 0) {

            int size = q.size();

            while(size != 0) {
                size--;

                int a = q.front().first;
                int b = q.front().second;
                q.pop();

                // Up
                if(a-1 >= 0 && grid[a-1][b] == 1) {
                    q.push({a-1, b});
                    grid[a-1][b] = 2;
                    fresh--;
                }

                // Left
                if(b-1 >= 0 && grid[a][b-1] == 1) {
                    q.push({a, b-1});
                    grid[a][b-1] = 2;
                    fresh--;
                }

                // Down
                if(a+1 < grid.size() && grid[a+1][b] == 1) {
                    q.push({a+1, b});
                    grid[a+1][b] = 2;
                    fresh--;
                }

                // Right
                if(b+1 < grid[0].size() && grid[a][b+1] == 1) {
                    q.push({a, b+1});
                    grid[a][b+1] = 2;
                    fresh--;
                }
            }

            ans++;
        }
    }

    int orangesRotting(vector<vector<int>>& grid) {

        queue<pair<int,int>> q;
        int ans = 0;
        int fresh = 0;

        for(int i = 0; i < grid.size(); i++) {
            for(int j = 0; j < grid[0].size(); j++) {

                if(grid[i][j] == 2) {
                    q.push({i, j});
                }
                else if(grid[i][j] == 1) {
                    fresh++;
                }
            }
        }

        if(fresh == 0) return 0;

        bfs(grid, q, ans, fresh);

        if(fresh != 0) return -1;

        return ans;
    }
};