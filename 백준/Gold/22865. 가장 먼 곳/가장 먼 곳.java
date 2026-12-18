import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class Main {
	private static int N, M;
	private static List<int[]>[] adj;

	private static final int FRIENDS_COUNT = 3;
	private static final int INF = 1_000_000_000;

	private static int[] dijkstra(int[] friends) {
		int[] dist = new int[N + 1];
		Arrays.fill(dist, INF);

		PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));

		for (int i = 0; i < FRIENDS_COUNT; i++) {
			int node = friends[i];
			dist[node] = 0;
			pq.add(new int[] { node, 0 });
		}

		while (!pq.isEmpty()) {
			int[] curr = pq.poll();

			int node = curr[0];
			int d = curr[1];

			if (d != dist[node]) {
				continue;
			}

			for (int[] edge : adj[node]) {
				int next = edge[0];
				int weight = edge[1];

				if (dist[next] > d + weight) {
					dist[next] = d + weight;
					pq.add(new int[] { next, d + weight });
				}
			}
		}

		return dist;
	}

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		StringBuilder sb = new StringBuilder();

		N = Integer.parseInt(br.readLine());

		adj = new ArrayList[N + 1];
		for (int node = 1; node < N + 1; node++) {
			adj[node] = new ArrayList<>();
		}

		int[] friends = new int[FRIENDS_COUNT];

		st = new StringTokenizer(br.readLine());

		for (int i = 0; i < FRIENDS_COUNT; i++) {
			friends[i] = Integer.parseInt(st.nextToken());
		}

		M = Integer.parseInt(br.readLine());

		for (int i = 0; i < M; i++) {
			st = new StringTokenizer(br.readLine());

			int nodeX = Integer.parseInt(st.nextToken());
			int nodeY = Integer.parseInt(st.nextToken());
			int weight = Integer.parseInt(st.nextToken());

			adj[nodeX].add(new int[] { nodeY, weight });
			adj[nodeY].add(new int[] { nodeX, weight });
		}

		int[] dist = dijkstra(friends);

		int answer = 0;
		int maxDist = 0;

		for (int node = 1; node < N + 1; node++) {
			if (dist[node] == INF || dist[node] == 0) {
				continue;
			}

			if (dist[node] > maxDist) {
				maxDist = dist[node];
				answer = node;
			}
		}

		System.out.println(answer);
	}
}