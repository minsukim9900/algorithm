import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;
import java.util.StringTokenizer;

public class Main {
	private static int N, M;
	private static List<int[]>[] adj;

	private static final int INF = 1_000_000_000;

	private static int bfs(int start, int end) {
		int[][] dist = new int[2][N + 1];

		for (int i = 0; i < 2; i++) {
			Arrays.fill(dist[i], INF);
		}

		dist[0][start] = 0;
		dist[1][start] = 0;

		Deque<int[]> dq = new ArrayDeque<>();

		dq.add(new int[] { start, 0, 0 });
		dq.add(new int[] { start, 0, 1 });

		while (!dq.isEmpty()) {
			int[] curr = dq.poll();

			int node = curr[0];
			int d = curr[1];
			int s = curr[2];

			if (d != dist[s][node]) {
				continue;
			}

			if (node == end) {
				return d;
			}

			for (int[] edge : adj[node]) {
				int next = edge[0];
				int state = edge[1];

				int nd = s == state ? d : d + 1;

				if (dist[state][next] > nd) {
					dist[state][next] = nd;

					if (nd == d) {
						dq.addFirst(new int[] { next, nd, state });
					} else {
						dq.addLast(new int[] { next, nd, state });
					}
				}
			}
		}
		return 0;
	}

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		StringTokenizer st;

		st = new StringTokenizer(br.readLine());

		N = Integer.parseInt(st.nextToken());
		M = Integer.parseInt(st.nextToken());

		adj = new ArrayList[N + 1];

		for (int node = 1; node < N + 1; node++) {
			adj[node] = new ArrayList<>();
		}

		for (int i = 0; i < M; i++) {
			st = new StringTokenizer(br.readLine());

			int nodeX = Integer.parseInt(st.nextToken());
			int nodeY = Integer.parseInt(st.nextToken());
			int state = Integer.parseInt(st.nextToken());

			adj[nodeX].add(new int[] { nodeY, state });
			adj[nodeY].add(new int[] { nodeX, state });
		}

		st = new StringTokenizer(br.readLine());

		int start = Integer.parseInt(st.nextToken());
		int end = Integer.parseInt(st.nextToken());

		System.out.println(bfs(start, end));
	}
}
