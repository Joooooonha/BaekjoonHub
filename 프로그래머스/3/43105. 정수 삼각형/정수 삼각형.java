import java.util.*;

class Solution {
    public int solution(int[][] triangle) {
        
        dp(triangle);
        
        Arrays.sort(triangle[triangle.length-1]);
        return triangle[triangle.length-1][triangle.length-1];
    }
    
    void dp(int[][] triangle){
        
        for(int row =1 ; row<triangle.length; row++){
            for(int col=0; col<row+1; col++){
                int max = 0;
                for(int i=-1; i<1; i++){
                    int parentRow = row-1;
                    int parentCol = col+i;
                    if(parentCol<0||row<=parentCol) continue;
                    max = (max < triangle[parentRow][parentCol])? triangle[parentRow][parentCol] : max;
                }
                triangle[row][col]+=max;
            }
        }
    }
}