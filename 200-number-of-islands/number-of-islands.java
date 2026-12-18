class Solution {
    public int numIslands(char[][] grid) {
         int n=grid.length;
         int m=grid[0].length;
       int val[][]=new int[n][m];
       int res=0; 
       for( int i=0;i<n;i++){
        for( int j=0;j<m;j++){
            if(grid[i][j]=='1' && val[i][j]==0){
                dfs(grid,i,j,n,m,val);
                 res++;
            }
        }
       }
       return res;
    }
   static boolean  valid( int i,int j, int n, int m){
         if( i>=0&& i<n && j<m && j>=0){
            return true;
         }
         return false;
    }
   static void dfs( char [][]rid,  int i,int j , int n,int m ,int[][] val){
         val[i][j] = 1;
         int x[]={-1,1,0,0};
         int y[]={0,0,-1,1};
         for( int k=0;k<4;k++){
             int row=i+x[k];
             int col=j+y[k];
             if( valid(row,col,n,m) && rid[row][col]=='1' && val[row][col]==0){
                  val[row][col]=1;
                 dfs(rid,row,col,n,m,val); 
             }
         }
    }
}