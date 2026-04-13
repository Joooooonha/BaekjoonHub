import java.util.*;

class Solution {
    public int solution(String name) {
        
        return greedy(name);
    }
    
    int greedy(String name){
        
        int totalLength = name.length();
        int verticalMove = 0;
        
        List<Integer> location = new ArrayList<>();
        
        for(int index = 0; index<totalLength; index ++){
            int move = ((name.charAt(index)-'A')<=0)?0:name.charAt(index)-'A';
            if(index!=0 && move!=0){
                location.add(index);
            }
            verticalMove += ((26-move)<move)?26-move:move;
        }
        
        int horizontalMove = totalLength - 1;
        
        for(int i = 0; i<totalLength; i++){
            int next = i+1;
            while(next<totalLength && name.charAt(next)=='A'){
                next++;
            }
            horizontalMove = Math.min(horizontalMove, i+i+(totalLength - next));
            horizontalMove = Math.min(horizontalMove, i+(totalLength - next)*2);
        }
        
        return verticalMove+horizontalMove;
    }
}