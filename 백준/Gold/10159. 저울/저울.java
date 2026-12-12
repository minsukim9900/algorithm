import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
	private static int N, M;
	private static int[][] adj;

	private static final int INF = 100_000_000;

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		StringBuilder sb = new StringBuilder();

		N = Integer.parseInt(br.readLine());
		adj = new int[N + 1][N + 1];

		for (int nodeX = 1; nodeX < N + 1; nodeX++) {
			for (int nodeY = 1; nodeY < N + 1; nodeY++) {
				adj[nodeX][nodeY] = INF;
			}
		}

		M = Integer.parseInt(br.readLine());

		for (int i = 0; i < M; i++) {
			st = new StringTokenizer(br.readLine());
			int a = Integer.parseInt(st.nextToken());
			int b = Integer.parseInt(st.nextToken());

			adj[a][b] = 1;
		}

		for (int k = 1; k < N + 1; k++) {
			for (int i = 1; i < N + 1; i++) {
				if (i == k) {
					continue;
				}

				for (int j = 1; j < N + 1; j++) {
					if (i == j || j == k) {
						continue;
					}

					adj[i][j] = Math.min(adj[i][j], adj[i][k] + adj[k][j]);
				}
			}
		}

		for (int nodeX = 0; nodeX < N + 1; nodeX++) {
			for (int nodeY = 0; nodeY < N + 1; nodeY++) {
				if (adj[nodeX][nodeY] != INF && adj[nodeX][nodeY] != 0) {
					adj[0][nodeY]++;
					adj[nodeX][0]++;
				}
			}
		}

		for (int nodeX = 1; nodeX < N + 1; nodeX++) {
			sb.append(N - 1 - adj[nodeX][0] - adj[0][nodeX]).append("\n");
		}

		System.out.println(sb.toString());
	}
}