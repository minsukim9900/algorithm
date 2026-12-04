import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class Main {
	private static int M, N;
	private static int[][] board, dp;

	private static final int[][] DELTA = { { -1, 0 }, { 1, 0 }, { 0, -1 }, { 0, 1 } };

	private static boolean isRange(int r, int c) {
		return r >= 0 && r < M && c >= 0 && c < N;
	}

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		StringTokenizer st;

		st = new StringTokenizer(br.readLine());

		M = Integer.parseInt(st.nextToken());
		N = Integer.parseInt(st.nextToken());

		board = new int[M][N];
		dp = new int[M][N];

		PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(b[2], a[2]));

		for (int r = 0; r < M; r++) {
			st = new StringTokenizer(br.readLine());

			for (int c = 0; c < N; c++) {
				int num = Integer.parseInt(st.nextToken());

				board[r][c] = num;
				pq.add(new int[] { r, c, num });
			}
		}

		dp[0][0] = 1;

		while (!pq.isEmpty()) {
			int[] curr = pq.poll();

			int r = curr[0];
			int c = curr[1];
			int num = curr[2];

			for (int d = 0; d < 4; d++) {
				int nr = r + DELTA[d][0];
				int nc = c + DELTA[d][1];

				if (isRange(nr, nc) && num > board[nr][nc]) {
					dp[nr][nc] += dp[r][c];
				}
			}
		}

		System.out.println(dp[M - 1][N - 1]);
	}
}