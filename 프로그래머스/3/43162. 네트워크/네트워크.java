import java.util.*;

class Solution {
    public int solution(int n, int[][] computers) {
        
        return bfs(n, computers);
    }
    
    int bfs(int n, int[][] computers){
        
        int count = 0;
        
        Queue<Integer> q = new LinkedList<>();
        
        boolean[] visited = new boolean[n];
        
        int cur;
        
        for(int i=0; i<n; i++){
            if(Arrays.stream(computers[i]).sum()==1) {
                count++;
                continue;
            }
            if(visited[i]) continue;
            
            visited[i]=true;
            q.offer(i);
            
            while(!q.isEmpty()){
                cur=q.poll();
                for(int index = 0; index<n; index++){
                    if(cur==index) continue;
                    if(computers[cur][index]==0) continue;
                    if(visited[index]) continue;
                    
                    visited[index]=true;
                    q.offer(index);
                }
            }
            count++;
        }
        return count;
    }
}