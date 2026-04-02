import java.util.*;

class Solution{
    public int solution(int[][] maps){
        int rows = maps.length;
        int cols = maps[0].length;
        
        return bfs(maps, rows, cols);
    }
    
    int bfs(int[][]maps, int rows, int cols){
        
        Queue<int[]> q = new LinkedList<>();
        
        int[][] distance = new int[rows][cols];
        for(int[] row : distance) Arrays.fill(row, -1);
        
        int[] dRow = new int[]{0,0,1,-1};
        int[] dCol = new int[]{1,-1,0,0};
        
        int[] cur = new int[]{0,0};
        distance[0][0]=1;
        q.offer(cur);
        
        int nextRow;
        int nextCol;
        while(!q.isEmpty()){
            cur=q.poll().clone();
    
            for(int i=0; i<4; i++){
                nextRow=cur[0]+dRow[i];
                nextCol=cur[1]+dCol[i];
                
                if(nextRow < 0 || nextRow >= rows || nextCol < 0 || nextCol >= cols) continue;
                if(maps[nextRow][nextCol]==0) continue;
                if(distance[nextRow][nextCol]!=-1) continue;
                
                distance[nextRow][nextCol] = distance[cur[0]][cur[1]]+1;
                q.offer(new int[]{nextRow,nextCol});
                
                if(nextRow==rows-1 && nextCol==cols-1) return distance[rows-1][cols-1];
            }
        }
        return -1;
    }
}