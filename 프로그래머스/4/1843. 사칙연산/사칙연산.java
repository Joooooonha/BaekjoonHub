import java.util.*;

class Solution {
    public int solution(String arr[]) {
        
        int size = (arr.length+1)/2;
        int[] num = new int[size];
        
        num[0] = Integer.parseInt(arr[0]);
        for(int i=1; i<size; i++){
            num[i] = (arr[i*2-1].equals("-")?
                      Integer.parseInt(arr[i*2])*(-1):Integer.parseInt(arr[i*2]));
        }
        
        int[][] dp = new int[size][size];
        
        for(int i=0; i<size; i++){
            dp[i][i] = num[i];
        }
        
        int tempMax;
        int tempMin;
        int max;
        int min;
        
        //System.out.println("max, min 초기값");
        int bound = 1;
        for(int index=0; index+1<size; index++){
            max = dp[index][index] + dp[index+1][index+1];
            //System.out.println("0. max = dp["+index+"]"+"["+index+"] + dp["+(index+1)+"]"+"["+(index+1)+"] = "+max);
            min = dp[index][index] + dp[index+1][index+1];
            //System.out.println("00. min = dp["+index+"]"+"["+index+"] + dp["+(index+bound)+"]"+"["+(index+1)+"] = "+min);
            
            
            if(num[index]<0){
                if(num[index+1]<0){
                    max = dp[index][index] - dp[index+1][index+1];
                    //System.out.println("000. max = dp["+index+"]"+"["+index+"] - dp["+(index+1)+"]"+"["+(index+1)+"] = "+max);
                }
                if(num[index+1]>=0){
                    min = dp[index][index] - dp[index+1][index+1];
                    //System.out.println("0000. min = dp["+index+"]"+"["+index+"] - dp["+(index+1)+"]"+"["+(index+1)+"] = "+min);
                }
            }
            dp[index][index+1]=max;
            dp[index+1][index]=min;
            //System.out.println("*dp["+(index)+"]["+(index+1)+"] = "+max+", dp["+(index+1)+"]["+(index)+"] = "+min);
        }
        
        for(bound=2; bound<size; bound++){
            //System.out.println("===bound "+bound+"===");        
            for(int index=0; index+bound<size; index++){
                max = dp[index][index] + dp[index+1][index+bound];
                //System.out.println("1. max = dp["+index+"]"+"["+index+"] + dp["+(index+1)+"]"+"["+(index+bound)+"] = "+max);
                min = dp[index][index] + dp[index+bound][index+1];
                //System.out.println("2. min = dp["+index+"]"+"["+index+"] + dp["+(index+bound)+"]"+"["+(index+1)+"] = "+min);
                //System.out.println("*max : "+max+", min : "+min);
                
                for(int point=1; point<bound; point++){
                    tempMax = dp[index][index+point] + dp[index+point+1][index+bound];
                    //System.out.println("3. tempMax = dp["+index+"]"+"["+(index+point)+"] + dp["+(index+point+1)+"]"+"["+(index+bound)+"] = "+tempMax);
                    tempMin = dp[index+point][index] + dp[index+bound][index+point+1];
                    //System.out.println("4. tempMin = dp["+(index+point)+"]"+"["+index+"] + dp["+(index+bound)+"]"+"["+(index+point+1)+"] = "+tempMin);
                    max = max < tempMax ? tempMax : max;
                    min = min > tempMin ? tempMin : min;
                    //System.out.println("*max : "+max+", min : "+min);
                    
                    if(num[index]<0){
                        tempMax = dp[index][index] - dp[index+point][index+1] + dp[index+point+1][index+bound];
                        //System.out.println("5. tempMax = dp["+index+"]"+"["+(index)+"] - dp["+(index+point)+"]"+"["+(index+1)+"] "+"+ dp["+(index+point+1)+"]["+(index+bound)+"]"+" = "+tempMax);
                        tempMin = dp[index][index] - dp[index+1][index+point] + dp[index+bound][index+point+1];
                        //System.out.println("6. tempMin = dp["+index+"]"+"["+(index)+"] - dp["+(index+1)+"]"+"["+(index+point)+"] "+"+ dp["+(index+bound)+"]["+(index+point+1)+"]"+" = "+tempMin);
                        max = max < tempMax ? tempMax : max;
                        min = min > tempMin ? tempMin : min;
                        //System.out.println("*max : "+max+", min : "+min);
                        
                        tempMax = dp[index][index] - dp[index+point][index+1] - dp[index+bound][index+point+1];
                        //System.out.println("7. tempMax = dp["+index+"]"+"["+(index)+"] - dp["+(index+point)+"]"+"["+(index+1)+"] "+"- dp["+(index+bound)+"]["+(index+point+1)+"]"+" = "+tempMax);
                        tempMin = dp[index][index] - dp[index+1][index+point] - dp[index+point+1][index+bound];
                        //System.out.println("8. tempMin = dp["+index+"]"+"["+(index)+"] - dp["+(index+1)+"]"+"["+(index+point)+"] "+"- dp["+(index+point+1)+"]["+(index+bound)+"]"+" = "+tempMin);
                        max = max < tempMax ? tempMax : max;
                        min = min > tempMin ? tempMin : min;
                        //System.out.println("*max : "+max+", min : "+min);
                        
                    }
                }
                
                dp[index][index+bound]=max;
                dp[index+bound][index]=min;
                //System.out.println("dp["+(index)+"]["+(index+bound)+"] = "+ dp[index][index+bound]);
                //System.out.println("dp["+(index+bound)+"]["+(index)+"] = "+ dp[index+bound][index]+"\n");
            }
        }
        
        //for(int[] dpVal : dp){
            //for(int i : dpVal){
                //System.out.print(i + " ");
            //}
            //System.out.println();
        //}
        return dp[0][size-1];
    }
}