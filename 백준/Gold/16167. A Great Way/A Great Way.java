import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class Main {
	private static int N, R;
	private static List<int[]>[] adj;

	private static final int INF = 2_000_000_000;

	private static String dijkstra() {
		int[] dist = new int[N + 1];
		Arrays.fill(dist, INF);

		dist[1] = 1;

		PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
		pq.add(new int[] { 1, 1 });

		while (!pq.isEmpty()) {
			int[] curr = pq.poll();

			int node = curr[0];
			int weight = curr[1];

			int dis = weight / 1000;
			int count = weight % 1000;

			if (weight != dist[node]) {
				continue;
			}

			if (node == N) {
				return String.valueOf(dis) + " " + String.valueOf(count);
			}

			for (int[] next : adj[node]) {
				int nextWeight = (dis + next[1]) * 1000 + count + 1;

				if (dist[next[0]] > nextWeight) {
					dist[next[0]] = nextWeight;
					pq.add(new int[] { next[0], nextWeight });
				}
			}
		}

		return "It is not a great way.";
	}

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		StringTokenizer st;

		st = new StringTokenizer(br.readLine());

		N = Integer.parseInt(st.nextToken());
		R = Integer.parseInt(st.nextToken());

		adj = new ArrayList[N + 1];
		for (int node = 1; node < N + 1; node++) {
			adj[node] = new ArrayList<>();
		}

		for (int i = 0; i < R; i++) {
			st = new StringTokenizer(br.readLine());

			int a = Integer.parseInt(st.nextToken());
			int b = Integer.parseInt(st.nextToken());
			int c = Integer.parseInt(st.nextToken());
			int d = Integer.parseInt(st.nextToken());
			int e = Integer.parseInt(st.nextToken());

			int weight = c + Math.max(0, e - 10) * d;

			adj[a].add(new int[] { b, weight });
		}

		System.out.println(dijkstra());
	}
}
