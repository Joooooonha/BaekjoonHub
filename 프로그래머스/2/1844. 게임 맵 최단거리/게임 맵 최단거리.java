import java.util.*;

class Solution {
        
    public int solution(int[][] maps) {
        
        int rowSize = maps.length;
        int columnSize = maps[0].length;
        
        int[][] scans = new int[][]{{1, 0},
                               {-1, 0},
                               {0, 1},
                               {0, -1}};
        
        Queue<int[]> q = new ArrayDeque<>();
        
        int[][] dist = new int [rowSize][columnSize];
        
        for(int[] temp : dist){
            Arrays.fill(temp, -1);
        }
        
        int currentRow=0;
        int currentCol=0;
        int nextRow;
        int nextCol;
        int[] node = new int[2];
        
        dist[currentRow][currentCol]=1;
        q.add(new int[]{0,0});
        while(!q.isEmpty()){
            node = q.poll();
            currentRow=node[0];
            currentCol=node[1];
            
            for(int[] scan : scans){
                nextRow=currentRow+scan[0];
                nextCol=currentCol+scan[1];
                
                try{
                    if(maps[nextRow][nextCol]!=1) continue;
                    if(dist[nextRow][nextCol]!=-1) continue;
                }
                catch(ArrayIndexOutOfBoundsException e){
                    continue;
                }
                dist[nextRow][nextCol]=dist[currentRow][currentCol]+1;
                q.add(new int[]{nextRow, nextCol});
            }
        }
        
        return dist[rowSize-1][columnSize-1];
    }
}