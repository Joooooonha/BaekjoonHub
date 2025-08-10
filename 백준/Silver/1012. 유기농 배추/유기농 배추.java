import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        StringBuilder sb = new StringBuilder();
        int total_testcase = Integer.parseInt(br.readLine());
        int total_cols;
        int total_rows;
        int total_cabbages;
        HashMap<String, cabbage> field = new HashMap<>();
        for(int case_index=0;case_index<total_testcase;case_index++) {
            st=new StringTokenizer(br.readLine());
            total_cols = Integer.parseInt(st.nextToken());
            total_rows = Integer.parseInt(st.nextToken());
            total_cabbages = Integer.parseInt(st.nextToken());
            int temp_col, temp_row;
            for(int cabbage_state_index=0;cabbage_state_index<total_cabbages;cabbage_state_index++) {
                cabbage temp_cabbage = new cabbage();
                st=new StringTokenizer(br.readLine());
                temp_col = Integer.parseInt(st.nextToken());
                temp_row = Integer.parseInt(st.nextToken());
                temp_cabbage.set(temp_col, temp_row);
                field.put(temp_cabbage.getLocation(), temp_cabbage);
            }
//            System.out.println("field = " + field);
            sb.append(calculate(total_cols, total_rows, field)).append("\n");
        }

        br.close();
        System.out.println(sb);
    }

    static int calculate(int total_cols, int total_rows, HashMap<String, cabbage> field) {
        int total_worm=0;
        cabbage mock;
        ArrayList<cabbage> near_cabbages = new ArrayList<>();
        Deque<cabbage> cabbages_stack = new ArrayDeque<>();
        while ((!field.isEmpty())||(!cabbages_stack.isEmpty())) {
//            System.out.println("\n\n\n=========================탐색 시작=========================");
            if(cabbages_stack.isEmpty()) {
//                System.out.println("45: if문 실행 => 새로운 기준 배추 등록");
                total_worm++;
                cabbage next_base_cabbage=field.get(field.keySet().iterator().next());
                //field.remove(next_base_cabbage.getLocation());
//                System.out.println("새로운 기준 배추 " + next_base_cabbage.getLocation());
                cabbages_stack.addFirst(next_base_cabbage);
//                System.out.println("49: 등록된 배추 수 = " + (long) cabbages_stack.size());
//                System.out.println("50: 새로운 기준 배추 " + cabbages_stack + "등록 완료");
            }
            else{
                mock = cabbages_stack.pop();
//                System.out.println("54: else문 실행 => 인근 배추 탐색\n현재 기준 배추 = "+mock.getLocation());
                int mock_col = mock.getCol();
                int mock_row = mock.getRow();

                if(!(mock_col-1<0)){
                    near_cabbages.add(new cabbage(mock_col - 1, mock_row)); //좌
//                    System.out.println("60: 좌 배추 탐색 등록");
                }
                if(!(mock_col+1>total_cols-1)){
                    near_cabbages.add(new cabbage(mock_col + 1, mock_row)); //우
//                    System.out.println("64: 우 배추 탐색 등록");
                }
                if(!(mock_row-1<0)){
                    near_cabbages.add(new cabbage(mock_col, mock_row-1)); //상
//                    System.out.println("68: 상 배추 탐색 등록");
                }
                if(!(mock_row+1>total_rows-1)){
                    near_cabbages.add(new cabbage(mock_col, mock_row+1)); //하
//                    System.out.println("72: 하 배추 탐색 등록");
                }

                for (cabbage c : near_cabbages) {
                    if (field.containsKey(c.getLocation())){
//                        System.out.println("77: "+c.getLocation() + " 배추 탐색 성공");
                        cabbages_stack.addLast(c);
                        field.remove(c.getLocation());
//                        System.out.println("80: 새로운 배추 field에서 제거 후 cabbages 목록에 등록 완료");
//                        System.out.println("81: 탐색 목록에 등록된 배추 수 = " + cabbages_stack.size());
                    }
                }
                field.remove(mock.getLocation());
//                System.out.println("85: 기준 배추 field에서 삭제 완료");
//                System.out.println("86: 현재 field에 남은 배추 수 = " + field.size());
            }
//            System.out.println("47: total_worm = " + total_worm);
        }
        return total_worm;
    }

    static class cabbage {
        int col;
        int row;
        String location;
        public cabbage() {
        }
        public cabbage(int col_val, int row_val) {
            set(col_val, row_val);
        }

        public void set(int col, int row) {
            if(col<0||row<0) {
//                System.out.println("범위 벗어남");
                return;
            }
            this.col = col;
            this.row = row;
            this.setLocation(col+" "+row);
        }

        public void setCol(int col) {
            this.col = col;
        }
        public void setRow(int row) {
            this.row = row;
        }

        public int getCol() {
            return col;
        }
        public int getRow() {
            return row;
        }

        public void setLocation(String location) {
            this.location = location;
        }

        public String getLocation(){
            return location;
        }
        // equals & hashCode 필수! (Set, Map 등에 사용할 때)
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof cabbage)) return false;
            cabbage p = (cabbage) obj;
            return col == p.col && row == p.row;
        }

        @Override
        public int hashCode() {
            return 31 * col + row;
        }
    }
}