import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {
	private static int N, S, E;
	private static List<int[]>[] adj;

	private static int[] bfs(int start) {
		int[] dist = new int[N + 1];
		Arrays.fill(dist, -1);
		dist[start] = 0;

		Queue<int[]> q = new ArrayDeque<>();
		q.add(new int[] { start, 0 });

		while (!q.isEmpty()) {
			int[] curr = q.poll();

			int node = curr[0];
			int d = curr[1];

			for (int[] edge : adj[node]) {
				int next = edge[0];
				int weight = edge[1];

				if (dist[next] == -1) {
					dist[next] = d + weight;
					q.add(new int[] { next, d + weight });
				}
			}
		}

		return dist;
	}

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		StringBuilder sb = new StringBuilder();

		st = new StringTokenizer(br.readLine());

		N = Integer.parseInt(st.nextToken());
		S = Integer.parseInt(st.nextToken());
		E = Integer.parseInt(st.nextToken());

		if (S == E) {
			System.out.println(0);
			return;
		}

		adj = new ArrayList[N + 1];
		for (int node = 1; node < N + 1; node++) {
			adj[node] = new ArrayList<>();
		}

		for (int i = 0; i < N - 1; i++) {
			st = new StringTokenizer(br.readLine());

			int nodeX = Integer.parseInt(st.nextToken());
			int nodeY = Integer.parseInt(st.nextToken());
			int weight = Integer.parseInt(st.nextToken());

			adj[nodeX].add(new int[] { nodeY, weight });
			adj[nodeY].add(new int[] { nodeX, weight });
		}

		int[] distS = bfs(S);
		int[] distE = bfs(E);

		int answer = Integer.MAX_VALUE;

		for (int curr = 1; curr < N + 1; curr++) {
			int s = distS[curr];

			for (int[] edge : adj[curr]) {
				int next = edge[0];

				int e = distE[next];

				answer = Math.min(answer, s + e);
			}
		}

		System.out.println(answer);
	}
}