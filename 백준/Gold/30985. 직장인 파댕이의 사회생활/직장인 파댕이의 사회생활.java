import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class Main {
	private static int N, M, K;
	private static List<int[]>[] adj;
	private static long[] floorWeight;

	private static final long INF = Long.MAX_VALUE;

	private static long dijkstra() {
		long[][] dist = new long[2][N + 1];

		for (int i = 0; i < 2; i++) {
			Arrays.fill(dist[i], INF);
		}

		dist[0][1] = 0;

		PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(a[1], b[1]));

		pq.add(new long[] { 1, 0, 0 });

		while (!pq.isEmpty()) {
			long[] curr = pq.poll();

			int node = (int) curr[0];
			long d = curr[1];
			int state = (int) curr[2];

			if (d != dist[state][node]) {
				continue;
			}

			if (state == 1 && node == N) {
				return d;
			}

			for (int[] next : adj[node]) {
				if (dist[state][next[0]] > d + next[1]) {
					dist[state][next[0]] = d + next[1];
					pq.add(new long[] { next[0], d + next[1], state });
				}
			}

			if (state == 0 && floorWeight[node] >= 0) {
				long nd = d + floorWeight[node];

				if (dist[1][node] > nd) {
					dist[1][node] = nd;
					pq.add(new long[] { node, nd, 1 });
				}
			}
		}

		return -1;
	}

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		StringTokenizer st;

		st = new StringTokenizer(br.readLine());
		N = Integer.parseInt(st.nextToken());
		M = Integer.parseInt(st.nextToken());
		K = Integer.parseInt(st.nextToken());

		adj = new ArrayList[N + 1];

		for (int node = 1; node < N + 1; node++) {
			adj[node] = new ArrayList<>();
		}

		for (int i = 0; i < M; i++) {
			st = new StringTokenizer(br.readLine());

			int nodeX = Integer.parseInt(st.nextToken());
			int nodeY = Integer.parseInt(st.nextToken());
			int weight = Integer.parseInt(st.nextToken());

			adj[nodeX].add(new int[] { nodeY, weight });
			adj[nodeY].add(new int[] { nodeX, weight });
		}

		floorWeight = new long[N + 1];

		st = new StringTokenizer(br.readLine());

		for (int node = 1; node < N + 1; node++) {
			floorWeight[node] = Long.parseLong(st.nextToken()) * (K - 1);
		}

		System.out.println(dijkstra());
	}
}