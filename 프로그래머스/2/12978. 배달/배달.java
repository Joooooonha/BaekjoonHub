import java.util.*;

class Solution {
    
    static class Node{
        int dest;
        int cost;
        
        public Node(int dest, int cost){
            this.dest=dest;
            this.cost=cost;
        }
    }
    
    public int solution(int N, int[][] road, int K) {
        
        ArrayList<Node>[] adjList = new ArrayList[N+1];
        for(int i=0; i<N+1; i++){
            adjList[i]=new ArrayList<>();
        }
        for(int[] town : road){
            adjList[town[0]].add(new Node(town[1], town[2]));
            adjList[town[1]].add(new Node(town[0], town[2]));
        }
        
        int[] dist = new int[N+1];
        Arrays.fill(dist, Integer.MAX_VALUE);
              
        int start=1;
        dist[start]=0;
        
        PriorityQueue<Node> pq = new PriorityQueue<>((o1, o2)->Integer.compare(o1.cost, o2.cost));
        pq.add(new Node(start, 0));
        
        while(!pq.isEmpty()){
            Node current = pq.poll();
            
            if(dist[current.dest] < current.cost) continue;
            
            for(Node target : adjList[current.dest]){
                if(current.cost+target.cost<dist[target.dest]){
                    dist[target.dest]=current.cost+target.cost;
                    pq.add(new Node(target.dest, dist[target.dest]));
                }
            }
        }
        
        int count=0;
        for(int d : dist){
            if (d<=K) count++;
        }
        
        return count;
    }
    
}