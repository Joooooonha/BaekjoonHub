import java.util.*;

class Solution {
    public int solution(int n, int[][] computers) {
        int totalNetworkNumber = 0;
        
        int[] networkInfo = new int[n];
        Arrays.fill(networkInfo,0);
        
        Deque<Integer> stack = new ArrayDeque<>();
        
        for(int index=0; index<n; index++){
            if(networkInfo[index]!=0) continue;
        
            networkInfo[index]=Arrays.stream(networkInfo).max().getAsInt()+1;
            stack.push(index);
            
            while(!stack.isEmpty()){
                int current=stack.pop();
                for(int target=0; target<n; target++){
                    if(computers[current][target]==0) continue;
                    if(networkInfo[target]!=0) continue;
                    
                    networkInfo[target]=networkInfo[index];
                    stack.push(target);
                }
            }
        }
        
        return Arrays.stream(networkInfo).max().getAsInt();
    }
}