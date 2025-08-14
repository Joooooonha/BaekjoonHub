import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static int [][] field;
    static int[] result = new int[2];;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        StringBuilder sb = new StringBuilder();

        int N = Integer.parseInt(br.readLine());
        field = new int[N][N];
        for (int i = 0; i < N; i++) {
            st=new StringTokenizer(br.readLine());
            for (int j = 0; j < N; j++) {
                field[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        cutting(0, 0, N);
        sb.append(result[0]).append("\n").append(result[1]).append("\n");//하얀색->파란색 순서 출력
        System.out.println(sb);
//        System.out.println("field = " + Arrays.deepToString(field));
    }
    static void cutting(int startPointX, int startPointY, int size) {
//        System.out.println("현재 다루는 종이 : "+"startPointX = " + startPointX+", startPointY = " + startPointY+", size = " + size);
        if (size==1) {
            if (field[startPointX][startPointY] == 1) { //색종이 종류가 1=파란색인 경우
//                System.out.println("1칸 파란색 종이");
                result[1]++; // 파란색 종이 개수 값 증가
                return;
            }
            else { // 색종이 종류 0=흰색인 경우
//                System.out.println("1칸 하얀색 종이");
                result[0]++; // 하얀색 종이 개수 값 증가
                return;
            }
        }
        else if (size < 0) {
            return;
        }
        int sum = 0; //종류 같은지 비교하기
        for (int i = startPointX; i < startPointX + size; i++) {
            for (int j = startPointY; j < startPointY + size; j++) {
                sum += field[i][j];
            }
        }
        if (sum == 0) {
//            System.out.println(size*size+"칸 하얀색 종이");
            result[0]++;
        }
        else if (sum == size*size) {
//            System.out.println(size*size+"칸 파란색 종이");
            result[1]++;
        }
        else {
            cutting(startPointX, startPointY, size / 2);
            cutting(startPointX + size / 2, startPointY, size / 2);
            cutting(startPointX, startPointY + size / 2, size / 2);
            cutting(startPointX + size / 2, startPointY + size / 2, size / 2);
        }
    }
}
