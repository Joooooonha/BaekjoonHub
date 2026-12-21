import java.util.*;

class Solution {
    public int solution(int n, int[][] wires) {
        
        int min=n;
        
        Deque<Integer> q = new ArrayDeque<>();
        
        for(int cutWire=0; cutWire<wires.length; cutWire++){
            
            boolean[] linked = new boolean[n+1];
            
            linked[1]=true;
            q.add(1);
            int count=1;
            while(!q.isEmpty()){
                int now = q.poll();
                int dest;
                for(int wireNumber=0; wireNumber<wires.length; wireNumber++){
                    if(wireNumber==cutWire) continue;
                    
                    int[] wire = wires[wireNumber];                    
                    
                    if(wire[0]==now) dest=wire[1];
                    else if(wire[1]==now) dest=wire[0];
                    else continue;
                    
                    if(linked[dest]) continue;
                    // System.out.print("["+now+", "+dest+"] ");
                    
                    linked[dest]=true;
                    count++;
                    // System.out.println(linked[dest]);
                    q.add(dest);
                }
                
            }
            // System.out.println(count);
            min=(min>Math.abs(n-2*count)
                 ?Math.abs(n-2*count):min);
        }
        
        return min;
    }
}