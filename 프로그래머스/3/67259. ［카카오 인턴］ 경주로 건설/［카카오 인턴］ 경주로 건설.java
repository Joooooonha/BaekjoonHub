import java.util.*;

class Solution {
    static final int INF = Integer.MAX_VALUE/2;
    static final int HORIZONTAL = 0;
    static final int VERTICAL = 1;
    
    public int solution(int[][] board) {
        int size = board.length;
        
        int [][][] distLists = new int[size][size][2];
        for(int[][] lists : distLists){
            for(int[] dist : lists){
                dist[HORIZONTAL]=INF;
                dist[VERTICAL]=INF;
            }
        }
        distLists[0][0][HORIZONTAL]=0;
        distLists[0][0][VERTICAL]=0;
        
        PriorityQueue<Block> pq = new PriorityQueue<>((b1, b2)->Integer.compare(b1.cost, b2.cost));
        Block start = new Block(0,0,0);
        start.link(new Block(0,0,0));
        pq.add(start);
        
        int[][] moves = new int[][]{{1,0},
                                 {0,1},
                                 {-1,0},
                                 {0,-1}};
        
        while(!pq.isEmpty()){
            Block now = pq.poll();
            if(now.row==size-1&&now.col==size-1) return now.cost;
            for(int[] move : moves){
                try{
                    Block next= new Block(now.row+move[0], now.col+move[1], 100);
                    
                    if(board[next.row][next.col]!=0) continue;
                    
                    if(isCorner(now, next)){
                        next.cost+=500;
                    }
                    
                    int direction;
                    int compare;
                    if(now.row==next.row){
                        direction=HORIZONTAL;
                    }
                    else{
                        direction=VERTICAL;
                    }
                    compare=1-direction;
                    
                    if((distLists[now.row][now.col][direction] < now.cost)){
                        if(distLists[now.row][now.col][compare]+500 < now.cost) {
                            continue;
                        }
                    }
                    
                    if(now.cost+next.cost < distLists[next.row][next.col][direction]){
                        distLists[next.row][next.col][direction]=now.cost+next.cost;
                        Block result = new Block(next.row, next.col, distLists[next.row][next.col][direction]);
                        result.link(new Block(now));
                        pq.add(result);
                    }
                }catch(IndexOutOfBoundsException e){}
            }
        }
        
        return Arrays.stream(distLists[size-1][size-1]).min().getAsInt();
    }
    
    static class Block{
        int row;
        int col;
        int cost;
        Block link;
        
        Block(int r, int c, int cst){
            row = r;
            col = c;
            cost = cst;
        }
        Block(Block block){
            row=block.row;
            col=block.col;
            cost=block.cost;
            link = block.link;
        }
        void link(Block block){
            this.link=new Block(block);
        }
    }
    
    static boolean isCorner(Block now, Block next){
        Block link = now.link;
        return (link.row==next.row
                ||link.col==next.col
                ||next.row+next.col<=1)
            ?false:true;
    }
}