import java.util.*;

class Solution {
    public int solution(int n, int[] lost, int[] reserve) {
        
        return greedy(n, lost, reserve);
    }
    
    public int greedy(int n, int[] lost, int[] reserve){
        
        TreeSet<Integer> lostSet = new TreeSet<>();
        TreeSet<Integer> reserveSet = new TreeSet<>();
        
        for(int studentNum : lost){
            lostSet.add(studentNum);
        }
        for(int studentNum : reserve){
            reserveSet.add(studentNum);
        }
        
        Iterator<Integer> it = lostSet.iterator();
        while(it.hasNext()){
            int studentNum = it.next();
            if(reserveSet.contains(studentNum)){
                it.remove();
                reserveSet.remove(studentNum);
            }
        }
        
        for(int studentNum : reserveSet){
            
            if(lostSet.contains(studentNum-1)){
                lostSet.remove(studentNum-1);
                continue;
            }
            
            else if(lostSet.contains(studentNum+1)){
                lostSet.remove(studentNum+1);
                continue;
            }
        }
        
        return n-lostSet.size();
    }
}