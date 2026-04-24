import java.util.*;

class Solution {
    public int solution(int[][] gameBoard, int[][] table) {
        
        List<List<int[]>> boardFigures = new ArrayList<>();
        List<List<int[]>> tableFigures = new ArrayList<>();
        
        bfs(gameBoard, boardFigures, 0);
        bfs(table, tableFigures, 1);
        
        int totalFill = 0;
        
        for(List<int[]> board : boardFigures){
            for(int tableIndex=0; tableIndex<tableFigures.size(); tableIndex++){
                if(compare(board, tableFigures.get(tableIndex))){
                    totalFill+=tableFigures.get(tableIndex).size();
                    tableFigures.remove(tableIndex);
                    break;
                }
            }    
        }
        return totalFill;
    }
    
    void bfs(int[][] grid, List<List<int[]>> figures, int offset){
        
        int maxSize = grid.length;
        
        boolean[][] visited = new boolean[maxSize][maxSize];
        
        int[] yMove = {0, 0, -1, 1};
        int[] xMove = {-1, 1, 0, 0};
        
        Queue<int[]> stack = new LinkedList<>();
        
        for(int x = 0; x<maxSize; x++){
            for(int y=0; y<maxSize; y++){
                if(grid[y][x]!=offset) continue;
                if(visited[y][x]) continue;
                
                List<int[]> figure = new ArrayList<>();
                    
                visited[y][x]=true;
                stack.offer(new int[]{y,x});
                figure.add(stack.peek());
                while(!stack.isEmpty()){
                    int[] cur = stack.poll();
                    int curY;
                    int curX;
                    
                    for(int i=0; i<4; i++){
                        curY = cur[0]+yMove[i];
                        curX = cur[1]+xMove[i];
                        
                        if(curY<0 || curY>=maxSize) continue;
                        if(curX<0 || curX>=maxSize) continue;
                        if(grid[curY][curX]!=offset) continue;
                        if(visited[curY][curX]) continue;
                            
                        visited[curY][curX]=true;
                        figure.add(new int[]{curY,curX});
                        stack.offer(new int[]{curY, curX});
                    }
                }
                
                figure.sort((a,b)->a[0]!=b[0]?a[0]-b[0]:a[1]-b[1]);
                int yNormalizing = figure.get(0)[0];
                int xNormalizing = figure.get(0)[1];
                for(int[] node : figure){
                    node[0]-=yNormalizing;
                    node[1]-=xNormalizing;
                }
                figures.add(figure);
            }
        }   
    }
    
    boolean compare(List<int[]> board, List<int[]> table){
        
        if(board.size()!=table.size()) return false;
        
        List<int[]> tempBoard = new ArrayList<>();
        for(int[] node : board) tempBoard.add(new int[]{node[0], node[1]});
        
        boolean isEqual;
        
        for(int i=0; i<4; i++){
            isEqual = true;
            
            for(int index = 0; index<tempBoard.size(); index++){
                if(tempBoard.get(index)[0]!=table.get(index)[0] || tempBoard.get(index)[1]!=table.get(index)[1]){
                    isEqual = false;
                    break;
                }
            }
            
            if(isEqual) return isEqual;
            
            for(int[] node : tempBoard){
                int tempY=node[0];
                node[0]=(-1)*node[1];
                node[1]=tempY;
            }
            tempBoard.sort((a,b)->a[0]!=b[0]?a[0]-b[0]:a[1]-b[1]);
            int yMin = tempBoard.get(0)[0];
            int xMin = tempBoard.get(0)[1];
            for(int[] node : tempBoard){
                node[0] -= yMin;
                node[1] -= xMin;
            }
        }
        return false;
    }
}