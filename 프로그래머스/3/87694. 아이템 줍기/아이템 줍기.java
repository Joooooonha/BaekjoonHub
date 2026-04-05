import java.util.*;

class Solution {
    
    static int[][] inputRectangle;
    
    public int solution(int[][] rectangles, int characterX, int characterY, int itemX, int itemY) {
    
        inputRectangle=rectangles;
        
        return bfs(characterX, characterY, itemX, itemY)/2;
    }
    
    int bfs(int characterX, int characterY, int itemX, int itemY){
        
        int[] curLocation = new int[2];
        int[] nextLocation = new int[2];
        
        Queue<int[]> q = new LinkedList<>();
        
        int[][] distance = new int[101][101];
        for(int[] dist : distance) Arrays.fill(dist, -1);
        
        int[] dX = {0, 0, 1, -1};
        int[] dY = {1, -1, 0, 0};
        
        distance[characterX*2][characterY*2] = 0;
        q.offer(new int[]{characterX*2, characterY*2});
        
        while(!q.isEmpty()){
            curLocation = q.poll();
            
            for(int i=0; i<4; i++){
                nextLocation[0] = curLocation[0]+dX[i];
                nextLocation[1] = curLocation[1]+dY[i];
                
                if(!isValidPath(nextLocation)) continue;
                if(!(distance[nextLocation[0]][nextLocation[1]]==-1)) continue;
                
                distance[nextLocation[0]][nextLocation[1]]=distance[curLocation[0]][curLocation[1]]+1;
                if(nextLocation[0]==itemX*2 && nextLocation[1]==itemY*2) return distance[nextLocation[0]][nextLocation[1]];
                q.offer(new int[]{nextLocation[0], nextLocation[1]});
            }
        }
        return 0;
    }
    
    boolean isValidPath(int[] location){
        
        int x = location[0];
        int y = location[1];
        
        if(x<0 || 100<x || y<0 || 100<y) return false;
            
        for(int[] rectangle : inputRectangle){
            if(rectangle[0]*2<x && x<rectangle[2]*2){
                if(rectangle[1]*2<y && y<rectangle[3]*2)
                    return false;
            }
        }
        
        for(int[] rectangle : inputRectangle){
            if(rectangle[0]*2<=x && x<=rectangle[2]*2){
                if(y==rectangle[1]*2 || y==rectangle[3]*2)
                    return true;
            }
            
            if(rectangle[1]*2<=y && y<=rectangle[3]*2){
                if(x==rectangle[0]*2 || x==rectangle[2]*2)
                    return true;
            }
        }
        return false;
    }
}