import java.util.*;

class Solution {
    public int solution(int m, int n, int[][] puddles) {
        boolean[][] isPuddle = new boolean[m][n];
        for(int[] puddle : puddles){
            isPuddle[puddle[0]-1][puddle[1]-1] = true;
        }
        
        return (int)dp(m, n, isPuddle);
    }
    
    long dp(int m, int n, boolean[][] isPuddle){
        
        long[][] pathes = new long[m][n];
        for(long[] path : pathes) Arrays.fill(path, 0);
        pathes[0][0] = 1;
        
        int[][] moves = new int[][]{{0,1}, {1,0}};
        
        for(int row=0; row<m; row++){
            for(int col=0; col<n; col++){
                if(isPuddle[row][col]) continue;
                if(row > 0) pathes[row][col] += pathes[row-1][col];
                if(col > 0) pathes[row][col] += pathes[row][col-1];
                pathes[row][col] %= 1000000007;
            }
        }
        return pathes[m-1][n-1];
    }
}