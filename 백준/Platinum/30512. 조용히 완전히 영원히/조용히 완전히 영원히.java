import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
	private static int N, Q;
	private static int[] nums;
	private static int[] lazyValue, lazyTime;
	private static int[] result, count;

	private static final int INF = 1_000_000_001;

	private static void update(int node, int nodeLeft, int nodeRight, int queryLeft, int queryRight, int x, int time) {
		if (queryRight < nodeLeft || nodeRight < queryLeft) {
			return;
		}

		if (queryLeft <= nodeLeft && nodeRight <= queryRight) {
			if (x < lazyValue[node]) {
				lazyValue[node] = x;
				lazyTime[node] = time;
			}

			return;
		}

		int mid = (nodeLeft + nodeRight) >> 1;
		int next = node << 1;

		update(next, nodeLeft, mid, queryLeft, queryRight, x, time);
		update(next + 1, mid + 1, nodeRight, queryLeft, queryRight, x, time);
	}

	private static void calculateFinalValues(int node, int nodeLeft, int nodeRight, int minValue, int lastUpdateTime) {
		if (lazyValue[node] < minValue || (lazyValue[node] == minValue && lazyTime[node] < lastUpdateTime)) {
			minValue = lazyValue[node];
			lastUpdateTime = lazyTime[node];
		}

		if (nodeLeft == nodeRight) {
			if (nums[nodeLeft] <= minValue) {
				result[nodeLeft] = nums[nodeLeft];
				count[0]++;
			} else {
				result[nodeLeft] = minValue;
				count[lastUpdateTime]++;
			}

			return;
		}

		int mid = (nodeLeft + nodeRight) >> 1;
		int next = node << 1;

		calculateFinalValues(next, nodeLeft, mid, minValue, lastUpdateTime);
		calculateFinalValues(next + 1, mid + 1, nodeRight, minValue, lastUpdateTime);
	}

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();

		StringTokenizer st;

		N = Integer.parseInt(br.readLine());

		nums = new int[N + 1];
		result = new int[N + 1];
		lazyValue = new int[N * 4 + 1];
		lazyTime = new int[N * 4 + 1];

		Arrays.fill(lazyValue, INF);

		st = new StringTokenizer(br.readLine());
		for (int i = 1; i < N + 1; i++) {
			nums[i] = Integer.parseInt(st.nextToken());
		}

		Q = Integer.parseInt(br.readLine());

		count = new int[Q + 1];

		for (int time = 1; time < Q + 1; time++) {
			st = new StringTokenizer(br.readLine());

			int queryLieft = Integer.parseInt(st.nextToken());
			int queryRight = Integer.parseInt(st.nextToken());
			int x = Integer.parseInt(st.nextToken());

			update(1, 1, N, queryLieft, queryRight, x, time);
		}

		calculateFinalValues(1, 1, N, INF, 0);

		for (int i = 1; i < N + 1; i++) {
			sb.append(result[i]).append(' ');
		}
		sb.append("\n");

		int forgotten = count[0];

		for (int i = 1; i < Q + 1; i++) {
			forgotten += count[i];
			sb.append(forgotten).append(' ');
		}

		System.out.println(sb.toString());
	}
}