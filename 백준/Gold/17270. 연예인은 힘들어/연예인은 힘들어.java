import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class Main {
	private static int V, M, J, S;
	private static List<int[]>[] adj;

	private static final int INF = 100_000_000;

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		StringTokenizer st;

		st = new StringTokenizer(br.readLine());

		V = Integer.parseInt(st.nextToken());
		M = Integer.parseInt(st.nextToken());

		adj = new ArrayList[V + 1];
		for (int node = 1; node < V + 1; node++) {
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

		st = new StringTokenizer(br.readLine());

		J = Integer.parseInt(st.nextToken());
		S = Integer.parseInt(st.nextToken());

		int[] distJ = dijkstra(J);
		int[] distS = dijkstra(S);

		int minTotal = INF;
		int answer = -1;

		for (int node = 1; node < V + 1; node++) {
			if (node == J || node == S) {
				continue;
			}

			minTotal = Math.min(minTotal, distJ[node] + distS[node]);
		}

		int minJ = INF;

		for (int node = 1; node < V + 1; node++) {
			if (node == J || node == S) {
				continue;
			}

			int dj = distJ[node];
			int ds = distS[node];

			if (dj + ds > minTotal) {
				continue;
			}

			if (dj > ds) {
				continue;
			}

			if (dj < minJ) {
				minJ = dj;
				answer = node;
			}
		}

		System.out.println(answer);
	}

	private static int[] dijkstra(int start) {
		PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));

		int[] dist = new int[V + 1];

		Arrays.fill(dist, INF);
		dist[start] = 0;

		pq.add(new int[] { start, 0 });

		while (!pq.isEmpty()) {
			int[] curr = pq.poll();

			int node = curr[0];
			int d = curr[1];

			if (dist[node] != d) {
				continue;
			}

			for (int[] nextInfo : adj[node]) {
				int next = nextInfo[0];
				int nextD = d + nextInfo[1];

				if (dist[next] > nextD) {
					dist[next] = nextD;

					pq.add(new int[] { next, nextD });
				}
			}

		}

		return dist;
	}
}
