import java.util.*;

class Solution {
    public int solution(int[][] routes) {

        return greedy(routes);
    }
    
    int greedy(int[][] routes){
        
        Arrays.sort(routes,(a, b)->a[1]-b[1]);
        
        int count = 0;
        
        count++;
        int latestCamera=routes[0][1];
        
        for(int[] route : routes){
            if(route[0]<=latestCamera) continue;
            count++;
            latestCamera=route[1];
        }
        
        return count;
    }
}