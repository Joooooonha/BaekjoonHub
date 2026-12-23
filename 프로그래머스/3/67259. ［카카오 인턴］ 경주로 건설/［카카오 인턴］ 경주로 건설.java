import java.util.*;

class Solution {
    static final int INF = Integer.MAX_VALUE/2;
    static final int HORIZONTAL = 0;
    static final int VERTICAL = 1;
    
    public int solution(int[][] board) {
        int size = board.length;
        
        //distLists[행][열][방향] = 그 방향(가로/세로)으로 해당 칸에 들어온 최소 비용
        int [][][] distLists = new int[size][size][2]; //0:HORIZONTAL(가로) 1:VERTICAL(세로)
        for(int[][] lists : distLists){
            for(int[] dist : lists){
                dist[HORIZONTAL]=INF; //INF: 아직 그 방향으로 도달하지 않음
                dist[VERTICAL]=INF;
            }
        }
        //시작 칸은 양쪽 방향 모두 비용 0
        distLists[0][0][HORIZONTAL]=0;
        distLists[0][0][VERTICAL]=0;
        
        //cost가 작은 Block부터 꺼냄
        PriorityQueue<Block> pq = new PriorityQueue<>((b1, b2)->Integer.compare(b1.cost, b2.cost));
        Block start = new Block(0,0,0);
        start.link(new Block(0,0,0));
        pq.add(start);
        
        int[][] moves = new int[][]{{1,0},  //하
                                 {0,1},  //우
                                 {-1,0}, //상
                                 {0,-1}};//좌
        
        while(!pq.isEmpty()){
            Block now = pq.poll();
            
            for(int[] move : moves){
                try{
                    Block next= new Block(now.row+move[0], now.col+move[1], 100); //cost=이번 이동에 드는 비용, 기본 100
                    
                    if(board[next.row][next.col]!=0) continue;
                    
                    if(isCorner(now, next)){ //코너면 500 추가
                        next.cost+=500;
                    }
                    
                    int direction; //now -> next 이동 방향 (0:가로, 1:세로)
                    int compare;   //아래에서 next 칸의 어느 방향 비용과 비교할지
                    if(now.row==next.row){ //행이 같으면 가로 이동
                        direction=HORIZONTAL;
                    }
                    else{ //행이 다르면 세로 이동
                        direction=VERTICAL;
                    }
                    compare=1-direction;
                    
                    if((distLists[now.row][now.col][direction] < now.cost)){ //now 칸에 같은 방향으로 더 싸게 온 기록이 있음
                        if(distLists[now.row][now.col][compare]+500 < now.cost) {
                            continue; //코너 비용 500을 더해도 그쪽이 더 쌈 => 가망 x
                        }
                    }
                    
                    
                    
                    if(now.cost+next.cost < distLists[next.row][next.col][direction]){ //next 칸의 compare 방향 비용과 비교
                        distLists[next.row][next.col][direction]=now.cost+next.cost; //next 칸의 이동 방향 비용을 갱신
                        Block result = new Block(next.row, next.col, distLists[next.row][next.col][direction]);
                        result.link(new Block(now));
                        pq.add(result);
                    }
                }catch(IndexOutOfBoundsException e){}
            }
        }
        
        //도착 칸의 가로/세로 비용 중 작은 값
        return Arrays.stream(distLists[size-1][size-1]).min().getAsInt();
    }
    
    static class Block{
        int row;
        int col;
        int cost;
        Block link; //이전 칸
        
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
    
    //이전 칸(now.link)과 next가 같은 행이나 열이면 직선 => false, 시작 칸과 그 바로 옆 칸도 false, 나머지는 코너 => true
    static boolean isCorner(Block now, Block next){
        Block link = now.link;
        return (link.row==next.row
                ||link.col==next.col
                ||next.row+next.col<=1)
            ?false:true;
    }
}