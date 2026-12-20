import java.util.*;

class Solution {
    public int solution(String[] maps) {
        //S부터 L까지 dfs 후 L부터 E까지 dfs
        
        int mapsRow=maps.length;
        int mapsCol=maps[0].length();
        
        int startRow=-1;
        int startCol=-1;
        int leverRow=-1;
        int leverCol=-1;
        int exitRow=-1;
        int exitCol=-1;
        for(int i=0; i<mapsRow; i++){
            if(startRow!=-1 && leverRow!=-1 && exitRow!=-1) break;
            for(int j=0; j<mapsCol; j++){
                if(maps[i].charAt(j)=='S'){startRow=i; startCol=j; continue;}
                if(maps[i].charAt(j)=='L'){leverRow=i; leverCol=j; continue;}
                if(maps[i].charAt(j)=='E'){exitRow=i; exitCol=j; continue;}
            }
        }
            
        int[][] leverDist = new int[mapsRow][mapsCol];
        bfs(maps, startRow, startCol, leverRow, leverCol, 'L', leverDist);
        int[][] exitDist = new int[mapsRow][mapsCol];
        bfs(maps, leverRow, leverCol, exitRow, exitCol, 'E', exitDist);
        
        return (leverDist[leverRow][leverCol]==-1||exitDist[exitRow][exitCol]==-1)
            ?-1:leverDist[leverRow][leverCol]+exitDist[exitRow][exitCol];
    }
    
    void bfs(String[] maps, int startRow, int startCol, int targetRow, int targetCol, char target, int[][] dists){
        
        int mapsRow=maps.length;
        int mapsCol=maps[0].length();
        int[][] moves = new int[][]{{1,0},
                                 {0,1},
                                 {-1,0},
                                 {0,-1}};
        
        for(int[] dist : dists){
            Arrays.fill(dist,-1);
        }
        
        Deque<int[]> q = new ArrayDeque<>();
        
        int[] currentNode = new int[]{startRow, startCol};
        dists[currentNode[0]][currentNode[1]]=0;
        q.add(currentNode);
        
        int testcount=1;
        while(!q.isEmpty()){
            currentNode=q.poll();
            for(int[] move : moves){
                int[] nextNode = new int[2];
                nextNode[0]=currentNode[0]+move[0];
                nextNode[1]=currentNode[1]+move[1];
                try{
                    if(dists[nextNode[0]][nextNode[1]]!=-1) {continue;}
                    if(maps[nextNode[0]].charAt(nextNode[1])=='X') {continue;}
                    dists[nextNode[0]][nextNode[1]]=dists[currentNode[0]][currentNode[1]]+1;
                    q.add(nextNode);
                    if(maps[nextNode[0]].charAt(nextNode[1])==target) {
                        q.clear();
                        return;
                    }
                }
                catch(IndexOutOfBoundsException e){continue;}
            }
        }
    }
}