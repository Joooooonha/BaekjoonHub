import java.util.*;

class Solution {
    
    List<HashSet<Integer>> dp = new ArrayList<>();
    int n;
    
    public int solution(int N, int number) {
        
        n=N;
        
        for(int i=0; i<8; i++){
            HashSet<Integer> set = new HashSet<>();
            
            StringBuilder sb = new StringBuilder().append(n);
            for(int j=0; j<i; j++) sb.append(n);
            set.add(Integer.parseInt(sb.toString()));
            
            dp.add(set);
        }
        
        return find(number);
    }
    
    int find(int target){
        
        if(n==target) return 1;
        
        for(int k=2; k<=8; k++){
            HashSet<Integer> dpSetK = dp.get(k-1);
            for(int i=1; i<k; i++){
                HashSet<Integer> pdSet1 = dp.get(i-1);
                HashSet<Integer> pdSet2 = dp.get(k-i-1);
                
                for(int opd1 : pdSet1){
                    for(int opd2 : pdSet2){
                        dpSetK.add(opd1+opd2);
                        dpSetK.add(opd1-opd2);
                        dpSetK.add(opd1*opd2);
                        if(opd2!=0) dpSetK.add(opd1/opd2);
                    }
                }
                
            }
            if(dpSetK.contains(target)) return k;
        }
        
        return -1;
    }
}