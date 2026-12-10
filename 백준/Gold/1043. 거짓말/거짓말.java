import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Main {
	private static int N, M;
	private static boolean[] members;
	private static List<Integer>[] adj;
	private static long flag = 0L;

	private static void dfs(int node, boolean[] visited) {
		flag |= (1L << node);
		visited[node] = true;

		for (int next : adj[node]) {
			if (visited[next]) {
				continue;
			}

			dfs(next, visited);
		}
	}

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;

		st = new StringTokenizer(br.readLine());

		N = Integer.parseInt(st.nextToken());
		M = Integer.parseInt(st.nextToken());

		members = new boolean[N + 1];
		adj = new ArrayList[N + 1];

		for (int node = 1; node < N + 1; node++) {
			adj[node] = new ArrayList<>();
		}

		st = new StringTokenizer(br.readLine());
		int truthCount = Integer.parseInt(st.nextToken());

		for (int i = 0; i < truthCount; i++) {
			int idx = Integer.parseInt(st.nextToken());

			members[idx] = true;
		}

		long[] party = new long[M];

		for (int i = 0; i < M; i++) {
			st = new StringTokenizer(br.readLine());

			int count = Integer.parseInt(st.nextToken());

			int[] buffer = new int[count];

			for (int j = 0; j < count; j++) {
				int num = Integer.parseInt(st.nextToken());
				buffer[j] = num;
				party[i] |= (1L << num);
			}

			for (int j = 0; j < count - 1; j++) {
				for (int k = j + 1; k < count; k++) {
					adj[buffer[j]].add(buffer[k]);
					adj[buffer[k]].add(buffer[j]);
				}
			}
		}

		boolean[] visited = new boolean[N + 1];

		for (int node = 1; node < N + 1; node++) {
			if (visited[node] || !members[node]) {
				continue;
			}

			dfs(node, visited);
		}

		int count = 0;

		for (long p : party) {
			if ((p & flag) != 0) {
				count++;
			}
		}

		System.out.println(M - count);
	}
}