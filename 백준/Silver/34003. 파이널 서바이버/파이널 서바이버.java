import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        boolean[][] present = new boolean[8][8];
        int K = 0;

        // 1) 입력 읽기 & 남아있는 블록 수 K 계산
        for (int i = 0; i < 8; i++) {
            String line = br.readLine();
            for (int j = 0; j < 8; j++) {
                if (line.charAt(j) == 'O') {
                    present[i][j] = true;
                    K++;
                }
            }
        }

        // 2) 전체 경우의 수 C(K,4)
        double denom = comb(K, 4);

        // 3) 모든 꼭짓점에 대해 확률 계산 & 최대 갱신
        int bestR = 1, bestC = 1;
        double bestP = -1.0;

        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                // 네 칸 중 남아있는 블록 개수 T
                int T = 0;
                if (present[i][j])     T++;
                if (present[i][j+1])   T++;
                if (present[i+1][j])   T++;
                if (present[i+1][j+1]) T++;

                // 생존 확률 P 계산
                double P;
                if (denom == 0) {
                    // K<4 인 경우(이론상 게임이 끝난 상태)라면
                    P = (T > 0 ? 1.0 : 0.0);
                } else {
                    double numer = comb(K - T, 4);
                    P = 1.0 - numer / denom;
                }

                // 최대 확률일 때만 갱신 (동률은 첫 등장 좌표 유지)
                if (P > bestP) {
                    bestP = P;
                    bestR = i + 1;  // 1-index 로 출력
                    bestC = j + 1;
                }
            }
        }

        // 4) 결과 출력: 행 열, 그리고 확률(소수점 14자리)
        System.out.printf("%d %d\n%.14f\n", bestR, bestC, bestP);
    }

    // nCk 계산 (double 로 안전하게)
    static double comb(int n, int k) {
        if (n < k) return 0.0;
        double r = 1;
        for (int i = 0; i < k; i++) {
            r *= (n - i);
            r /= (i + 1);
        }
        return r;
    }
}