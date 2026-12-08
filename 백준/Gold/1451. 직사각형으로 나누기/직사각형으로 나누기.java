import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
	private static int N, M;
	private static long answer;
	private static int[][] nums, prefix;

	private static long cal(int sr, int sc, int er, int ec) {
		return prefix[er][ec] - prefix[sr - 1][ec] - prefix[er][sc - 1] + prefix[sr - 1][sc - 1];
	}

	private static void solve() {

		for (int i = 1; i < N; i++) {
			for (int j = i + 1; j < N; j++) {
				long a = cal(1, 1, i, M);
				long b = cal(i + 1, 1, j, M);
				long c = cal(j + 1, 1, N, M);

				answer = Math.max(answer, a * b * c);
			}
		}

		for (int i = 1; i < M; i++) {
			for (int j = i + 1; j < M; j++) {
				long a = cal(1, 1, N, i);
				long b = cal(1, i + 1, N, j);
				long c = cal(1, j + 1, N, M);

				answer = Math.max(answer, a * b * c);
			}
		}

		for (int r = 1; r < N; r++) {
			for (int c = 1; c < M; c++) {

				long a = cal(1, 1, r, c);
				long b = cal(1, c + 1, r, M);
				long d = cal(r + 1, 1, N, c);
				long e = cal(r + 1, c + 1, N, M);

				answer = Math.max(answer, (a + d) * b * e);

				answer = Math.max(answer, a * d * (b + e));

				answer = Math.max(answer, (a + b) * d * e);

				answer = Math.max(answer, a * b * (d + e));
			}
		}
	}

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;

		st = new StringTokenizer(br.readLine());

		N = Integer.parseInt(st.nextToken());
		M = Integer.parseInt(st.nextToken());

		nums = new int[N + 1][M + 1];
		prefix = new int[N + 1][M + 1];

		for (int r = 1; r <= N; r++) {
			String str = br.readLine();

			for (int c = 1; c <= M; c++) {
				nums[r][c] = str.charAt(c - 1) - '0';
			}
		}

		for (int r = 1; r <= N; r++) {
			int sum = 0;

			for (int c = 1; c <= M; c++) {
				sum += nums[r][c];

				prefix[r][c] = prefix[r - 1][c] + sum;
			}
		}

		solve();

		System.out.println(answer);
	}
}