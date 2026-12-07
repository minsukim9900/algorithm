import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
	private static int N, M;
	private static long[][] dp;

	private static long dfs(int left, int right) {
		if (left == right) {
			return 1;
		}

		if (dp[left][right] != -1) {
			return dp[left][right];
		}

		int remain = right - left + 1;
		int eaten = M - remain;

		long result = 0L;

		boolean isLunch = eaten % 3 == 1;
		boolean isLeftLunch = left % 3 == 1;
		boolean isRightLunch = right % 3 == 1;

		if (isLunch == isLeftLunch) {
			result += dfs(left + 1, right);
		}

		if (isLunch == isRightLunch) {
			result += dfs(left, right - 1);
		}

		return dp[left][right] = result;
	}

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		StringTokenizer st;

		N = Integer.parseInt(br.readLine());
		M = 3 * N;

		dp = new long[M][M];

		for (int r = 0; r < M; r++) {
			Arrays.fill(dp[r], -1);
		}

		System.out.println(dfs(0, M - 1));
	}
}