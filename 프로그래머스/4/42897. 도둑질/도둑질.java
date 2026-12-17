import java.util.*;

class Solution {
    
    static int solution(int[] money){
        int size = money.length;
        if(size==3){return Arrays.stream(money).max().getAsInt();}

        int[] dp1 = new int[2]; //money[0]부터 시작
        int[] dp2 = new int[2]; //money[1]부터 시작

        boolean isFirstHouseContain;
        boolean isLastHouseContain;

        dp1[0]=money[0];
        isFirstHouseContain = true;
        dp2[0]=money[1];

        if(dp1[0]>=money[1]){
            isFirstHouseContain = true;
            isLastHouseContain = false;
            dp1[1]=dp1[0];
        }
        else{
            isFirstHouseContain = false;
            isLastHouseContain = true;
            dp1[1]=money[1];
        }
        dp2[1]=(dp2[0]>=money[2])?dp2[0]:money[2];

        int temp;
        for(int range=2; range<size-1; range++){
            if(dp1[1]>=dp1[0]+money[range]){
                dp1[0]=dp1[1];
                isLastHouseContain=false;
            }
            else{
                temp=dp1[1];
                dp1[1]=dp1[0]+money[range];
                dp1[0]=temp;
                if(range==2){isFirstHouseContain = true;}
                isLastHouseContain=true;
            }

            if(range+1<size-1){
                if((dp2[1]>=dp2[0]+money[range+1])){
                    dp2[0]=dp2[1];
                }
                else{
                    temp=dp2[1];
                    dp2[1]=dp2[0]+money[range+1];
                    dp2[0]=temp;
                }
            }
        }

        int compare;
        if(isFirstHouseContain){//dp2
            compare=dp2[0];
//            if(isLastHouseContain){//[0]
//                compare=dp2[0];//o o
//            }
//            else{//[1]
//                compare=dp2[1];//o x
//            }
        }
        else{//dp1
            if(isLastHouseContain){//[0]
                compare=dp1[0];//x o
            }
            else{//[1]
                compare=dp1[1];//x x
            }
        }

        if(dp1[1]>=compare+money[size-1]){
            return dp1[1];
        }
        else {
            return compare + money[size - 1];
        }
    }
}