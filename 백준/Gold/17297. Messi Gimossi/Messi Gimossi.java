import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
	private static final String BASE = "Messi Gimossi";
	private static final String SPACE = "Messi Messi Gimossi";

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		StringBuilder sb = new StringBuilder();

		int M = Integer.parseInt(br.readLine());

		System.out.println(solve(M));
	}

	private static String solve(int m) {
		long[] dp = new long[50];
		dp[1] = 5;
		dp[2] = 13;

		int n = 2;

		while (dp[n] < m) {
			n++;
			dp[n] = dp[n - 1] + dp[n - 2] + 1;
		}

		while (n > 2) {
			if (m <= dp[n - 1]) {
				n--;
			} else if (m == dp[n - 1] + 1) {
				return SPACE;
			} else {
				m -= dp[n - 1] + 1;
				n -= 2;
			}
		}

		char ch = BASE.charAt(m - 1);

		return ch == ' ' ? SPACE : String.valueOf(ch);
	}
}