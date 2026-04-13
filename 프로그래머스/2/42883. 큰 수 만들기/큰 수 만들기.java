import java.util.*;

class Solution {
    public String solution(String number, int k) {
        return greedy(number, k);
    }
    
    String greedy(String number, int k){
        
        Deque<Character> stack = new ArrayDeque<>();
        
        for(char c : number.toCharArray()){
            while(k>0 && !stack.isEmpty() && stack.peek() < c){
                stack.pop();
                k--;
            }
            stack.push(c);
        }
        
        while(k>0){
            stack.pop();
            k--;
        }
        
        StringBuilder sb = new StringBuilder();
        for(char c : stack) sb.append(c);
        
        return sb.reverse().toString();
    }
}