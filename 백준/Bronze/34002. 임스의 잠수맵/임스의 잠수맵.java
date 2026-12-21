import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int A = sc.nextInt(); // 이벤트 맵 분당 경험치
        int B = sc.nextInt(); // 심신 수련관 분당 경험치
        int C = sc.nextInt(); // VIP 사우나 분당 경험치
        int S = sc.nextInt(); // 심신 수련관 티켓 개수
        int V = sc.nextInt(); // VIP 사우나 티켓 개수
        int L = sc.nextInt(); // 현재 레벨
        sc.close();

        // 남은 필요 경험치
        long need = (250L - L) * 100;
        long time = 0;

        // 1) VIP 사우나 티켓부터 소모
        for (int i = 0; i < V && need > 0; i++) {
            long maxExp = 30L * C;
            if (need <= maxExp) {
                // 목표 달성에 필요한 최소 분
                long t = (need + C - 1) / C;
                time += t;
                need = 0;
                break;
            }
            need -= maxExp;
            time += 30;
        }

        // 2) 심신 수련관 티켓 소모
        for (int i = 0; i < S && need > 0; i++) {
            long maxExp = 30L * B;
            if (need <= maxExp) {
                long t = (need + B - 1) / B;
                time += t;
                need = 0;
                break;
            }
            need -= maxExp;
            time += 30;
        }

        // 3) 남은 경험치는 이벤트 맵으로 채우기
        if (need > 0) {
            long t = (need + A - 1) / A;
            time += t;
        }

        System.out.println(time);
    }
}