import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
	private static final int INF = 1_000_000_007;

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		StringTokenizer st;

		st = new StringTokenizer(br.readLine());

		int n = Integer.parseInt(st.nextToken());
		int m = Integer.parseInt(st.nextToken());

		long[][] dp = new long[n + 1][m + 1];

		dp[1][1] = 1;

		for (int r = 1; r < n + 1; r++) {
			for (int c = 1; c < m + 1; c++) {
				if (r == 1 && c == 1) {
					continue;
				}

				dp[r][c] += (dp[r - 1][c] % INF);
				dp[r][c] += (dp[r][c - 1] % INF);
				dp[r][c] += (dp[r - 1][c - 1] % INF);
				dp[r][c] %= INF;
			}
		}

		System.out.println(dp[n][m]);
	}
}