import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
	private static int M, N;
	private static int[][] board, dp;

	private static final int[][] DELTA = { { -1, 0 }, { 1, 0 }, { 0, -1 }, { 0, 1 } };

	private static boolean isRange(int r, int c) {
		return r >= 0 && r < M && c >= 0 && c < N;
	}

	private static int dfs(int r, int c) {
		if (r == M - 1 && c == N - 1) {
			return 1;
		}

		if (dp[r][c] != -1) {
			return dp[r][c];
		}

		dp[r][c] = 0;

		for (int d = 0; d < 4; d++) {
			int nr = r + DELTA[d][0];
			int nc = c + DELTA[d][1];

			if (isRange(nr, nc) && board[r][c] > board[nr][nc]) {
				dp[r][c] += dfs(nr, nc);
			}
		}

		return dp[r][c];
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

		for (int r = 0; r < M; r++) {
			Arrays.fill(dp[r], -1);
			st = new StringTokenizer(br.readLine());

			for (int c = 0; c < N; c++) {
				int num = Integer.parseInt(st.nextToken());

				board[r][c] = num;
			}
		}

		System.out.println(dfs(0, 0));
	}
}