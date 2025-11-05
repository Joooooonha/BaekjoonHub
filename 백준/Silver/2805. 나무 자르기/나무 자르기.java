import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        StringBuilder sb = new StringBuilder();

        st=new StringTokenizer(br.readLine());
        int N=Integer.parseInt(st.nextToken());
        int M=Integer.parseInt(st.nextToken());

        ArrayList<Integer> trees = new ArrayList<>();
        st=new StringTokenizer(br.readLine());
        int index = N;
        while (index-- > 0) {
            trees.add(Integer.parseInt(st.nextToken()));
        }

        int top = Collections.max(trees);
        int bottom = 0;
        int H = (bottom + top) / 2;
        ArrayList<Integer> temp = new ArrayList<>();
        while (true) {
//            System.out.println("\n\n====" + H + " 높이 절단기로 자르기 시작===="+"\ntop : "+top+" bottom : "+bottom);
            long total=0; // 또 반복문 안에서 누적 합에 쓰이는 변수 선언을 전역 변수로 설정해서 오류 났었음
            long get=0;
            for (int tree : trees) {
                if (tree > H) {
                    get=tree-H;
                    total += get;
//                    System.out.println(get + " 길이 나무 획득");
                }
            }
//            System.out.println("총 합 "+total+" 길이 나무 획득");

            if (total == M) {
//                System.out.println("H " + H + "높이 절단기에서 목표한 나무 " + total + " 획득");
                sb.append(H);
                System.out.println(sb);
                return;
            }
            else if (total > M) {
//                System.out.println("H " + H + "높이 절단기에서 " + (total-M) + " 만큼 초과 획득\n절단기 높이 상승");
                temp.add(H);
                bottom = H;
                H = (bottom + top) / 2;
            }
            else{
//                System.out.println("H " + H + "높이 절단기에서 " + (M-total) + " 만큼 부족\n절단기 높이 하강");
                top = H;
                H = (bottom + top) / 2;
            }

            if (H <= bottom) {
//                System.out.println("top : " + top + " bottom : " + bottom + " 자르기 종료");
                if(!temp.isEmpty()){
                    sb.append(Collections.max(temp));
                }
                else{
                    sb.append(0);
                }
                break;
            }
        }
        br.close();
        System.out.println(sb);
    }
}