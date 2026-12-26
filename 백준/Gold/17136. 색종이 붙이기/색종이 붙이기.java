import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    private static final int N = 10;
    private static final int[] COUNT = { 0, 5, 5, 5, 5, 5 };

    private static int[][] board;
    private static boolean[][] visited;
    private static int answer = Integer.MAX_VALUE;

    private static boolean canAttach(int sr, int sc, int len) {
        if (sr + len > N || sc + len > N || COUNT[len] == 0) {
            return false;
        }

        for (int r = sr; r < sr + len; r++) {
            for (int c = sc; c < sc + len; c++) {
                if (board[r][c] == 0 || visited[r][c]) {
                    return false;
                }
            }
        }

        return true;
    }

    private static void attach(int sr, int sc, int len, boolean flag) {
        for (int r = sr; r < sr + len; r++) {
            for (int c = sc; c < sc + len; c++) {
                visited[r][c] = flag;
            }
        }
    }

    private static void dfs(int idx, int count) {
        if (count >= answer) {
            return;
        }
        
        if (idx == N * N) {
            answer = Math.min(answer, count);
            return;
        }

        int r = idx / N;
        int c = idx % N;

        if (board[r][c] == 0 || visited[r][c]) {
            dfs(idx + 1, count);
            return;
        }

        for (int len = 5; len > 0; len--) {
            if (!canAttach(r, c, len)) {
                continue;
            }

            COUNT[len]--;
            attach(r, c, len, true);

            dfs(idx + 1, count + 1);

            COUNT[len]++;
            attach(r, c, len, false);
        }
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));
        StringTokenizer st;

        board = new int[N][N];
        visited = new boolean[N][N];

        for (int r = 0; r < N; r++) {
            st = new StringTokenizer(br.readLine());

            for (int c = 0; c < N; c++) {
                board[r][c] = Integer.parseInt(st.nextToken());
            }
        }

        dfs(0, 0);

        System.out.println(answer == Integer.MAX_VALUE ? -1 : answer);
    }
}