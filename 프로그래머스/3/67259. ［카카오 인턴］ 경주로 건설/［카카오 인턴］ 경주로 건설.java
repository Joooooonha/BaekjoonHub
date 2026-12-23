import java.util.*;

class Solution {
    public int solution(int[][] board) {
        //1. dfs 전체 비교(가로 세로 성분 변환 여부 => count++ count*500)
        //2. 다익스트라 가중치 활용 120m
        int size = board.length;
        
        PriorityQueue<Block>[][] distList = new PriorityQueue[size][size];
        for(int i=0; i<size; i++){
            for(int j=0; j<size; j++){
                distList[i][j] = new PriorityQueue<>((a, b)->Integer.compare(a.cost, b.cost));
                distList[i][j].add(new Block(i, j, 100000000));
            }
        }
        distList[0][0].peek().cost=0;
        distList[0][0].peek().linked=new Block(0,0,0);
        
        PriorityQueue<Block> pq = new PriorityQueue<>((b1, b2)->Integer.compare(b1.cost, b2.cost));
        pq.add(distList[0][0].peek());
        
        int[][] moves = new int[][]{{1,0},
                                 {0,1},
                                 {-1,0},
                                 {0,-1}};
        
        while(!pq.isEmpty()){
            Block now = pq.poll();
            
            for(int[] move : moves){        
                Block next = new Block(now.row+move[0], now.col+move[1], 100);

                try{
                    if(board[next.row][next.col]!=0) continue;
                    
                    PriorityQueue<Block> nowDistStatuses = distList[now.row][now.col];
                    if(!(now.cost < nowDistStatuses.peek().cost + 500)) continue;
                    
                    if(isCorner(now, next)){
                        if(1 < nowDistStatuses.size()){
                            Block first = nowDistStatuses.poll();
                            Block second = nowDistStatuses.poll();
                            now=second;
                            nowDistStatuses.add(first);
                            nowDistStatuses.add(second);
                        }
                        else{
                            next.cost+=500;
                        }
                    } 
                    
                    PriorityQueue<Block> nextDistStatuses = distList[next.row][next.col];
                    Block compare = nextDistStatuses.peek();
                    
                    if(now.cost+next.cost < compare.cost){
                        nextDistStatuses.clear();
                        nextDistStatuses.add(new Block(next.row, next.col, now.cost+next.cost));
                        nextDistStatuses.peek().link(now);
                        
                        if(compare.cost+500 < nextDistStatuses.peek().cost){
                            nextDistStatuses.add(new Block(compare));
                        }
                        pq.add(new Block(next.row, next.col, now.cost+next.cost));
                    }
                }catch(IndexOutOfBoundsException e){}
            }
        }
        return distList[size-1][size-1].peek().cost;
    }
    
    static class Block{
        int row;
        int col;
        int cost;
        Block linked;
        
        Block(int r, int c, int cst){
            row = r;
            col = c;
            cost = cst;
        }
        Block(Block block){
            row=block.row;
            col=block.col;
            cost=block.cost;
        }
        void link(Block block){
            linked=new Block(block);
        }
    }
    
    static boolean isCorner(Block now, Block next){
        Block linkedBlock=now.linked;
        return (Math.abs(linkedBlock.row-next.row)==2
                                        ||Math.abs(linkedBlock.col-next.col)==2
                                        ||next.row+next.col<=1)
                                        ?false:true;
    }
    
    
}