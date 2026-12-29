class Solution {
    public int numEnclaves(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        for(int i=0;i<n;i++){
            if(grid[i][0]==1){
                dfs(grid,i,0,n,m);
            }
            if(grid[i][m-1]==1) {
                dfs(grid,i,m-1,n,m);
        }
        
    }
    for(int j=0;j<m;j++){
       if(grid[0][j]==1){
                dfs(grid,0,j,n,m);
            }
            if(grid[n-1][j]==1) {
                dfs(grid,n-1,j,n,m);
        }
    }
    int count=0;
     for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (grid[i][j] == 1) {
                    count++;
                }
            }
        }

        return count;

    }
    private void dfs(int[][] grid,int row,int col,int n ,int m){
          // Boundary and water check
        if (row < 0 || row >= n ||
            col < 0 || col >= m ||
            grid[row][col] == 0) {
            return;
        }

        // Mark visited
        grid[row][col] = 0;

        // Up
        dfs(grid, row - 1, col, n, m);

        // Down
        dfs(grid, row + 1, col, n, m);

        // Left
        dfs(grid, row, col - 1, n, m);

        // Right
        dfs(grid, row, col + 1, n, m);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna