import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
	private static final int MAX = 501;

	private static int binarySearch(int s, int e, int target, int[] dp) {
		int result = 0;

		while (s <= e) {
			int mid = s + (e - s) / 2;

			if (dp[mid] > target) {
				result = mid;
				e = mid - 1;
			} else {
				s = mid + 1;
			}
		}

		return result;
	}

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;

		int N = Integer.parseInt(br.readLine());

		int[][] edges = new int[N][2];

		for (int i = 0; i < N; i++) {
			st = new StringTokenizer(br.readLine());

			int from = Integer.parseInt(st.nextToken());
			int to = Integer.parseInt(st.nextToken());

			edges[i][0] = from;
			edges[i][1] = to;
		}

		Arrays.sort(edges, (a, b) -> Integer.compare(a[0], b[0]));

		int[] dp = new int[N];
		dp[0] = edges[0][1];
		int idx = 1;

		for (int i = 1; i < N; i++) {
			int[] edge = edges[i];
			int target = edge[1];

			if (dp[idx - 1] < target) {
				dp[idx++] = target;
			} else {
				int sIdx = binarySearch(0, idx - 1, target, dp);
				dp[sIdx] = target;
			}
		}

		System.out.println(N - idx);
	}
}