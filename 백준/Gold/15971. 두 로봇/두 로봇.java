import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {
	private static int N, S, E;
	private static List<int[]>[] adj;

	private static int bfs() {
		boolean[] visited = new boolean[N + 1];
		visited[S] = true;

		Queue<int[]> q = new ArrayDeque<>();

		q.add(new int[] { S, 0, 0 });

		while (!q.isEmpty()) {
			int[] curr = q.poll();

			int node = curr[0];
			int d = curr[1];
			int maxWeight = curr[2];

			if (node == E) {
				return d - maxWeight;
			}

			for (int[] edge : adj[node]) {
				int next = edge[0];

				if (visited[next]) {
					continue;
				}
				visited[next] = true;

				int weight = edge[1];

				q.add(new int[] { next, d + weight, Math.max(maxWeight, weight) });
			}
		}

		return -1;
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

		System.out.println(bfs());
	}
}