class Solution {
    static int count = 0;
    static int staticTarget;
    
    public int solution(int[] numbers, int target) {
        //target을 만들 수 없는 경우 바로 0 return
        int sum =0;
        for(int num : numbers){
            sum+=num;
        }
        
        int remainder = sum-target;
        if(remainder<0) return 0;
        if(remainder%2 != 0) return 0;
        
        staticTarget=target;
        
        dfs(numbers, 0, 0);
            
        return count;
    }
    
    public void dfs(int[] numbers, int index, int sum){
        if(index==numbers.length){
            if(staticTarget==sum) count++;
            return;
        }
        
        dfs(numbers, index+1, sum+numbers[index]);
        dfs(numbers, index+1, sum-numbers[index]);
    }
    
}