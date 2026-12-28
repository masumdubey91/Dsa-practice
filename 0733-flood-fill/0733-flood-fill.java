class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int orignal=image[sr][sc];
if(orignal==color)return image;
        dfs(image,sr,sc,color,orignal);
        return image;

    }
    private void dfs(int[][] image,int row,int col,int color,int orignal){
        int n=image.length;
        int m=image[0].length;
        if(row<0 || col<0 || row>=n || col>=m || image[row][col]!=orignal){
            return;

        }
        image[row][col]=color;
        dfs(image,row-1,col,color,orignal);
          dfs(image,row+1,col,color,orignal);
            dfs(image,row,col-1,color,orignal);
              dfs(image,row,col+1,color,orignal);

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna