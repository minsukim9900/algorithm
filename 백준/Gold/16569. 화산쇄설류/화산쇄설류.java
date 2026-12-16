import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class Main {
    private static int M, N, V, X, Y;
    private static int[][] board;

    private static final int INF = 1_000_000_000;
    private static final int[][] DELTA = {
        { -1, 0 }, { 1, 0 }, { 0, -1 }, { 0, 1 }
    };

    private static boolean isRange(int r, int c) {
        return r >= 0 && r < M && c >= 0 && c < N;
    }

    private static int[] bfs(PriorityQueue<int[]> pq, int[][] dist, int[][] volcanoDist) {
        int maxHeight = board[X][Y];
        int time = 0;

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();

            int r = curr[0];
            int c = curr[1];
            int d = curr[2];
            int state = curr[3];

            int[][] currentDist = state == 0 ? dist : volcanoDist;

            if (currentDist[r][c] != d) {
                continue;
            }

            if (state == 0) {
                if (volcanoDist[r][c] <= d) {
                    continue;
                }

                if (maxHeight < board[r][c]) {
                    maxHeight = board[r][c];
                    time = d;
                }
            }

            for (int i = 0; i < 4; i++) {
                int nr = r + DELTA[i][0];
                int nc = c + DELTA[i][1];

                if (!isRange(nr, nc) || currentDist[nr][nc] <= d + 1) {
                    continue;
                }

                if (state == 0) {
                    if (board[nr][nc] == INF) {
                        continue;
                    }

                    if (volcanoDist[nr][nc] <= d + 1) {
                        continue;
                    }
                }

                currentDist[nr][nc] = d + 1;
                pq.add(new int[] { nr, nc, d + 1, state });
            }
        }

        return new int[] { maxHeight, time };
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        st = new StringTokenizer(br.readLine());

        M = Integer.parseInt(st.nextToken());
        N = Integer.parseInt(st.nextToken());
        V = Integer.parseInt(st.nextToken());

        board = new int[M][N];

        st = new StringTokenizer(br.readLine());

        X = Integer.parseInt(st.nextToken()) - 1;
        Y = Integer.parseInt(st.nextToken()) - 1;

        for (int r = 0; r < M; r++) {
            st = new StringTokenizer(br.readLine());

            for (int c = 0; c < N; c++) {
                board[r][c] = Integer.parseInt(st.nextToken());
            }
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>(
                (a, b) -> a[2] == b[2]
                        ? Integer.compare(b[3], a[3])
                        : Integer.compare(a[2], b[2]));

        int[][] dist = new int[M][N];
        int[][] volcanoDist = new int[M][N];

        for (int r = 0; r < M; r++) {
            Arrays.fill(dist[r], INF);
            Arrays.fill(volcanoDist[r], INF);
        }

        dist[X][Y] = 0;

        pq.add(new int[] { X, Y, 0, 0 });

        for (int i = 0; i < V; i++) {
            st = new StringTokenizer(br.readLine());

            int r = Integer.parseInt(st.nextToken()) - 1;
            int c = Integer.parseInt(st.nextToken()) - 1;
            int t = Integer.parseInt(st.nextToken());

            board[r][c] = INF;

            if (volcanoDist[r][c] > t) {
                volcanoDist[r][c] = t;
                pq.add(new int[] { r, c, t, 1 });
            }
        }

        int[] result = bfs(pq, dist, volcanoDist);

        System.out.println(result[0] + " " + result[1]);
    }
}