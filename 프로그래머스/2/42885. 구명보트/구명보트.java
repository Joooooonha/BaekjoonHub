import java.util.*;

class Solution {
    public int solution(int[] people, int limit) {
        
        return greedy(people, limit);
    }
    
    int greedy(int[] people, int limit){
        
        Arrays.sort(people);
        
        int totalBoatNum = 0;
        int indexFront = 0;
        int indexRear = people.length-1;
        
        while(indexFront<=indexRear){
            if(people[indexFront]+people[indexRear] <= limit) indexFront++;
            indexRear--;
            totalBoatNum++;
        }
        
        return totalBoatNum;
    }
}