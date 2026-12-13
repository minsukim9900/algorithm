import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {
    private static int N, K;

    private static final int MAX = 100_000;
    private static final int INF = 1_000_000;

    private static boolean isRange(int x) {
        return x >= 0 && x <= MAX;
    }

    private static int[] bfs() {
        int[] dist = new int[MAX + 1];
        int[] count = new int[MAX + 1];

        Arrays.fill(dist, INF);

        Queue<Integer> q = new ArrayDeque<>();

        dist[N] = 0;
        count[N] = 1;

        q.add(N);

        while (!q.isEmpty()) {
            int x = q.poll();

            if (x == K) {
                break;
            }

            int[] next = { x - 1, x + 1, x * 2 };

            for (int nx : next) {
                if (!isRange(nx)) {
                    continue;
                }

                if (dist[nx] > dist[x] + 1) {
                    dist[nx] = dist[x] + 1;
                    count[nx] = count[x];

                    q.add(nx);
                } else if (dist[nx] == dist[x] + 1) {
                    count[nx] += count[x];
                }
            }
        }

        return new int[] { dist[K], count[K] };
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());

        int[] result = bfs();

        System.out.println(result[0]);
        System.out.println(result[1]);
    }
}