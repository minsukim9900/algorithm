import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Main {
	private static int N, M;
	private static List<Integer>[] adj;

	private static int dfs(int depth, int node, boolean[] visited) {
		if (depth == 4) {
			return 1;
		}

		int result = 0;
		visited[node] = true;

		for (int next : adj[node]) {
			if (visited[next]) {
				continue;
			}

			result = Math.max(result, dfs(depth + 1, next, visited));
		}

		visited[node] = false;

		return result;
	}

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;

		st = new StringTokenizer(br.readLine());

		N = Integer.parseInt(st.nextToken());
		M = Integer.parseInt(st.nextToken());

		adj = new ArrayList[N];

		for (int node = 0; node < N; node++) {
			adj[node] = new ArrayList<>();
		}

		for (int i = 0; i < M; i++) {
			st = new StringTokenizer(br.readLine());

			int nodeX = Integer.parseInt(st.nextToken());
			int nodeY = Integer.parseInt(st.nextToken());

			adj[nodeX].add(nodeY);
			adj[nodeY].add(nodeX);
		}

		for (int node = 0; node < N; node++) {
			int result = dfs(0, node, new boolean[N]);

			if (result == 1) {
				System.out.println(1);
				return;
			}
		}

		System.out.println(0);
	}
}