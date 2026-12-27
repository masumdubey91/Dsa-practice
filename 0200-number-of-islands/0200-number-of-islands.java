class Solution {
    public int numIslands(char[][] grid) {
        int n =grid.length;
        int m=grid[0].length;
        int count=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]=='1'){
                 count++;
                dfs(grid,i,j,n,m);
            }
        }
        }
        return count;

    }
        
    
    private void dfs(char[][] grid,int row,int col,int n,int m ){
        if(row<0 || row>=n || col<0 || col>=m || grid[row][col]=='0')

        {return;}
        grid[row][col]='0';
        dfs(grid,row-1,col,n,m);
         dfs(grid,row+1,col,n,m);
          dfs(grid,row,col-1,n,m);
           dfs(grid,row,col+1,n,m);
        
    }

    }


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna