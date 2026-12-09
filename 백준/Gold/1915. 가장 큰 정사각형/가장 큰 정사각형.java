import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;

		st = new StringTokenizer(br.readLine());
		int N = Integer.parseInt(st.nextToken());
		int M = Integer.parseInt(st.nextToken());

		int[][] board = new int[N + 1][M + 1];

		for (int r = 1; r < N + 1; r++) {
			String str = br.readLine();
			for (int c = 1; c < M + 1; c++) {
				int num = str.charAt(c - 1) - '0';
				board[r][c] = num;
			}
		}

		int[][] dp = new int[N + 1][M + 1];

		int answer = 0;

		for (int r = 1; r < N + 1; r++) {
			int sum = 0;
			for (int c = 1; c < M + 1; c++) {
				if (board[r][c] == 0) {
					continue;
				}

				dp[r][c] = Math.min(dp[r - 1][c - 1], Math.min(dp[r - 1][c], dp[r][c - 1])) + 1;

				answer = Math.max(answer, dp[r][c]);
			}
		}

		System.out.println(answer * answer);
	}
}