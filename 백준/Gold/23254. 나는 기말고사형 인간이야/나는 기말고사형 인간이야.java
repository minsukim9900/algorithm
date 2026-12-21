import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        int[] score = new int[M];
        int[] plus = new int[M];

        st = new StringTokenizer(br.readLine());
        int answer = 0;
        for (int i = 0; i < M; i++) {
            score[i] = Integer.parseInt(st.nextToken());
            answer += score[i];
        }

        st = new StringTokenizer(br.readLine());
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(b[0], a[0]));
        for (int i = 0; i < M; i++) {
            plus[i] = Integer.parseInt(st.nextToken());
            int gain = Math.min(plus[i], 100 - score[i]);
            if (gain > 0) {
                pq.add(new int[]{gain, i});
            }
        }

        int time = 24 * N;

        while (time-- > 0 && !pq.isEmpty()) {
            int[] cur = pq.poll();
            int gain = cur[0];
            int idx = cur[1];

            answer += gain;
            score[idx] += gain;

            int nextGain = Math.min(plus[idx], 100 - score[idx]);
            if (nextGain > 0) {
                pq.add(new int[]{nextGain, idx});
            }
        }

        System.out.println(answer);
    }
}