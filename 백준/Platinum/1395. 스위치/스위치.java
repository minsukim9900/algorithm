import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
	private static int N, M;
	private static int[] tree;
	private static boolean[] lazy;

	private static void apply(int node, int nodeLeft, int nodeRight) {
		tree[node] = (nodeRight - nodeLeft + 1) - tree[node];

		if (nodeLeft != nodeRight) {
			lazy[node] = !lazy[node];
		}
	}

	private static void push(int node, int nodeLeft, int nodeRight) {
		if (!lazy[node] || nodeLeft == nodeRight) {
			return;
		}

		int mid = (nodeLeft + nodeRight) >> 1;
		int next = node << 1;

		apply(next, nodeLeft, mid);
		apply(next + 1, mid + 1, nodeRight);

		lazy[node] = false;
	}

	private static void update(int node, int nodeLeft, int nodeRight, int queryLeft, int queryRight) {
		if (queryRight < nodeLeft || nodeRight < queryLeft) {
			return;
		}

		if (queryLeft <= nodeLeft && nodeRight <= queryRight) {
			apply(node, nodeLeft, nodeRight);
			return;
		}

		push(node, nodeLeft, nodeRight);

		int mid = (nodeLeft + nodeRight) >> 1;
		int next = node << 1;

		update(next, nodeLeft, mid, queryLeft, queryRight);
		update(next + 1, mid + 1, nodeRight, queryLeft, queryRight);

		tree[node] = tree[next] + tree[next + 1];
	}

	private static int query(int node, int nodeLeft, int nodeRight, int queryLeft, int queryRight) {
		if (queryRight < nodeLeft || nodeRight < queryLeft) {
			return 0;
		}

		if (queryLeft <= nodeLeft && nodeRight <= queryRight) {
			return tree[node];
		}

		push(node, nodeLeft, nodeRight);

		int mid = (nodeLeft + nodeRight) >> 1;
		int next = node << 1;

		int left = query(next, nodeLeft, mid, queryLeft, queryRight);
		int right = query(next + 1, mid + 1, nodeRight, queryLeft, queryRight);

		return left + right;
	}

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();

		StringTokenizer st;

		st = new StringTokenizer(br.readLine());
		N = Integer.parseInt(st.nextToken());
		M = Integer.parseInt(st.nextToken());

		tree = new int[N * 4];
		lazy = new boolean[N * 4];

		for (int i = 0; i < M; i++) {
			st = new StringTokenizer(br.readLine());

			int op = Integer.parseInt(st.nextToken());
			int queryLeft = Integer.parseInt(st.nextToken());
			int queryRight = Integer.parseInt(st.nextToken());

			if (op == 0) {
				update(1, 1, N, queryLeft, queryRight);
			} else {
				sb.append(query(1, 1, N, queryLeft, queryRight)).append("\n");
			}
		}

		System.out.println(sb.toString());
	}
}