import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class Main {
	private static int N, M;
	private static int[] nums;
	private static long[] sumTree;

	private static long init(int node, int nodeLeft, int nodeRight) {
		if (nodeLeft == nodeRight) {
			return sumTree[node] = nums[nodeLeft];
		}

		int mid = (nodeLeft + nodeRight) >> 1;
		int next = node << 1;

		long left = init(next, nodeLeft, mid);
		long right = init(next + 1, mid + 1, nodeRight);

		return sumTree[node] = left + right;
	}

	private static long updateQuery(int node, int nodeLeft, int nodeRight, int queryIdx, int value) {
		if (queryIdx < nodeLeft || nodeRight < queryIdx) {
			return sumTree[node];
		}

		if (nodeLeft == nodeRight) {
			return sumTree[node] = value;
		}

		int mid = (nodeLeft + nodeRight) >> 1;
		int next = node << 1;

		long left = updateQuery(next, nodeLeft, mid, queryIdx, value);
		long right = updateQuery(next + 1, mid + 1, nodeRight, queryIdx, value);

		return sumTree[node] = left + right;
	}

	private static long getQuery(int node, int nodeLeft, int nodeRight, int queryLeft, int queryRight) {
		if (queryRight < nodeLeft || nodeRight < queryLeft) {
			return 0L;
		}

		if (queryLeft <= nodeLeft && nodeRight <= queryRight) {
			return sumTree[node];
		}

		int mid = (nodeLeft + nodeRight) >> 1;
		int next = node << 1;

		long left = getQuery(next, nodeLeft, mid, queryLeft, queryRight);
		long right = getQuery(next + 1, mid + 1, nodeRight, queryLeft, queryRight);

		return left + right;
	}

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		StringTokenizer st;

		N = Integer.parseInt(br.readLine());
		nums = new int[N];
		sumTree = new long[N * 4];

		st = new StringTokenizer(br.readLine());
		for (int i = 0; i < N; i++) {
			int num = Integer.parseInt(st.nextToken());

			nums[i] = num;
		}

		init(1, 0, N - 1);

		M = Integer.parseInt(br.readLine());
		int updateQueryCount = 0;

		PriorityQueue<int[]> pq = new PriorityQueue<>(
				(a, b) -> a[1] == b[1] ? Integer.compare(a[0], b[0]) : Integer.compare(a[1], b[1]));

		for (int m = 0; m < M; m++) {
			st = new StringTokenizer(br.readLine());

			int condition = Integer.parseInt(st.nextToken());

			if (condition == 1) {
				int i = Integer.parseInt(st.nextToken());
				int v = Integer.parseInt(st.nextToken());

				pq.add(new int[] { condition, ++updateQueryCount, i, v });
			} else {
				int k = Integer.parseInt(st.nextToken());
				int queryLeft = Integer.parseInt(st.nextToken());
				int queryRight = Integer.parseInt(st.nextToken());

				pq.add(new int[] { condition, k, k, queryLeft, queryRight, m });
			}
		}

		PriorityQueue<long[]> pq2 = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));

		while (!pq.isEmpty()) {
			int[] curr = pq.poll();

			int condition = curr[0];

			if (condition == 1) {
				int i = curr[2] - 1;
				int v = curr[3];

				updateQuery(1, 0, N - 1, i, v);
			} else {
				int k = curr[2];
				int queryLeft = curr[3] - 1;
				int queryRight = curr[4] - 1;
				int m = curr[5];

				long result = getQuery(1, 0, N - 1, queryLeft, queryRight);
				pq2.add(new long[] { m, result });
			}
		}

		while (!pq2.isEmpty()) {
			sb.append(pq2.poll()[1]).append("\n");
		}

		System.out.println(sb.toString());
	}
}