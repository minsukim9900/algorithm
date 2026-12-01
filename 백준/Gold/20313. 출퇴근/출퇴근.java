import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class Main {
	private static int N, M, A, B, K;
	private static int[][] weights;
	private static List<int[]>[] adj;

	private static final long INF = Long.MAX_VALUE;

	private static long dijkstra() {
		long[][] dist = new long[K + 1][N + 1];

		for (int i = 0; i < K + 1; i++) {
			Arrays.fill(dist[i], INF);
		}

		dist[0][A] = 0;

		PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(a[1], b[1]));
		pq.add(new long[] { A, 0, 0 });

		while (!pq.isEmpty()) {
			long[] curr = pq.poll();

			int node = (int) curr[0];
			long d = curr[1];
			int k = (int) curr[2];

			if (d != dist[k][node]) {
				continue;
			}

			if (node == B) {
				return d;
			}

			if (k + 1 <= K && dist[k + 1][node] > d) {
				dist[k + 1][node] = d;
				pq.add(new long[] { node, d, k + 1 });
			}

			for (int[] edge : adj[node]) {
				int next = edge[0];
				int idx = edge[1];
				long nextD = weights[k][idx] + d;

				if (dist[k][next] > nextD) {
					dist[k][next] = nextD;
					pq.add(new long[] { next, nextD, k });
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
		A = Integer.parseInt(st.nextToken());
		B = Integer.parseInt(st.nextToken());

		adj = new ArrayList[N + 1];
		for (int node = 1; node < N + 1; node++) {
			adj[node] = new ArrayList<>();
		}

		int[] initWeight = new int[M];

		for (int i = 0; i < M; i++) {
			st = new StringTokenizer(br.readLine());

			int u = Integer.parseInt(st.nextToken());
			int v = Integer.parseInt(st.nextToken());
			int w = Integer.parseInt(st.nextToken());

			initWeight[i] = w;
			adj[u].add(new int[] { v, i });
			adj[v].add(new int[] { u, i });
		}

		K = Integer.parseInt(br.readLine());

		weights = new int[K + 1][M];
		weights[0] = initWeight;

		for (int k = 1; k < K + 1; k++) {
			st = new StringTokenizer(br.readLine());

			for (int i = 0; i < M; i++) {
				weights[k][i] = Integer.parseInt(st.nextToken());
			}
		}

		System.out.println(dijkstra());
	}
}