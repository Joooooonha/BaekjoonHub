import java.util.*;

class Solution {
    public int solution(String begin, String target, String[] words) {
        
        return bfs(begin, target, words);
    }
    
    int bfs(String begin, String target, String[] words){
        
        Arrays.sort(words);
        if(Arrays.binarySearch(words, target)==-1) return 0;
        
        Queue<String> q = new LinkedList<>();

        Map<String, Integer> visited = new HashMap<>();
        
        String curWord;

        visited.put(begin, 0);
        q.offer(begin);
        
        while(!q.isEmpty()){
            curWord = q.poll();
            
            for(String nextWord : words){
                
                if(!isConvertable(curWord, nextWord)) continue;
                if(visited.putIfAbsent(nextWord, -1)!=null) continue;                
                
                visited.put(nextWord, visited.get(curWord)+1);
                if(nextWord.equals(target)) return visited.get(nextWord);
                q.offer(nextWord);
            }
        }
        return 0;
    }
    
    boolean isConvertable(String base, String compare){
        
        int count = 0;
        
        for(int index = 0; index<base.length(); index++){
            if(base.charAt(index)==compare.charAt(index)) continue;
            if(++count > 1) return false;
        }
        
        return true;
    }
}