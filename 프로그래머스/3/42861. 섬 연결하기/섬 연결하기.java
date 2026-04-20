import java.util.*;

class Solution {
    
    static int[] parents;
    
    public int solution(int n, int[][] costs) {
        
        return greedy(n, costs);
    }
    
    int greedy(int n, int[][] costs){
        
        parents = new int[n];
        for (int i = 0; i < n; i++) parents[i] = i;
        
        Arrays.sort(costs, (costFirst, costSecond)->costFirst[2]-costSecond[2]);
        
        int totalPath = 0;
        int count = 0;
        
        int head;
        int tail;
        int path;
        for(int[] cost : costs){
            head = cost[0];
            tail = cost[1];
            path = cost[2];
            
            if(find(head)==find(tail)) continue;
            
            union(head, tail);
            
            totalPath+=path;
            
            if(++count==n-1) break;
        }
        
        return totalPath;
    }
    
    int find(int islandIndex){
        
        if(parents[islandIndex] == islandIndex) return islandIndex;
        return parents[islandIndex]=find(parents[islandIndex]);
    }
    
    void union(int head, int tail){
        
        parents[find(tail)]= find(head);
    }
}