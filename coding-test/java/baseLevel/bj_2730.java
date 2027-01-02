/* 
문제: N*M크기의 두 행렬 A와 B가 주어졌을 때, 두 행렬을 더하는 프로그램을 작성하시오.

입력: 첫째 줄에 행렬의 크기 N 과 M이 주어진다. 둘째 줄부터 N개의 줄에 행렬 A의 원소 M개가 차례대로 주어진다. 
        이어서 N개의 줄에 행렬 B의 원소 M개가 차례대로 주어진다. N과 M은 100보다 작거나 같고, 
        행렬의 원소는 절댓값이 100보다 작거나 같은 정수이다.

출력: 첫째 줄부터 N개의 줄에 행렬 A와 B를 더한 행렬을 출력한다. 행렬의 각 원소는 공백으로 구분한다.
*/

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class bj_2730 {

    public static void main(String[] args) {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        try{
            String nm = br.readLine();

            StringTokenizer st = new StringTokenizer(nm);
            
            int n = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());

            if(n > 0 || m > 0){
                n *= 2;
                int[][] nms = new int[n][m];

                for(int i = 0; i < n; i++){
                    String row = br.readLine();
                    StringTokenizer rows = new StringTokenizer(row);

                    for(int j = 0; j < m; j++){
                        nms[i][j] = Integer.parseInt(rows.nextToken());
                    }
                }

                for(int k = 0; k < (n/2); k++) {
                    for(int q = 0; q < m; q++) {
                        int sum = nms[k][q] + nms[k+(n/2)][q];
                        System.out.print(sum + " ");
                    }
                    System.out.print("\n");
                }
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
