import java.util.*;

class Solution {

    static int totalTicketNum;
    static String[][] tickets;
    static String[] path;
    static boolean[] used;
    static int depth=0;
    
    public String[] solution(String[][] inputTickets) {
        
        tickets=inputTickets;
        totalTicketNum = tickets.length;
        path = new String[totalTicketNum+1];
        used = new boolean[totalTicketNum];
        
        Arrays.sort(tickets, (a, b) -> a[1].compareTo(b[1]));
        
        path[0]="ICN";
        dfs("ICN");
        
        return path;
    }
    
    boolean dfs(String departure){
        
        for(int index=0; index<totalTicketNum; index++){
            if(used[index]) continue;
            if(!tickets[index][0].equals(departure)) continue;
            
            used[index]=true;
            path[++depth]=tickets[index][1];
            
            if(depth==totalTicketNum) return true;
            
            if(dfs(tickets[index][1])) return true;

            path[depth--] = null;
            used[index]=false;
        }
        return false;
    }
}