import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Main {
	private static int N, M, K;
	private static List<Integer>[] adj;
	private static int[] count;
	private static int[] in;

	private static final String POSSIBLE = "King-God-Emperor";
	private static final String IMPOSSIBLE = "Lier!";

	public static void main(String[] args) throws Exception {

		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;

		st = new StringTokenizer(br.readLine());
		N = Integer.parseInt(st.nextToken());
		M = Integer.parseInt(st.nextToken());
		K = Integer.parseInt(st.nextToken());

		adj = new ArrayList[N + 1];
		count = new int[N + 1];
		in = new int[N + 1];

		for (int node = 1; node < N + 1; node++) {
			adj[node] = new ArrayList<>();
		}

		for (int i = 0; i < M; i++) {
			st = new StringTokenizer(br.readLine());
			int nodeX = Integer.parseInt(st.nextToken());
			int nodeY = Integer.parseInt(st.nextToken());

			adj[nodeX].add(nodeY);
			in[nodeY]++;
		}

		for (int i = 0; i < K; i++) {
			st = new StringTokenizer(br.readLine());

			int command = Integer.parseInt(st.nextToken());
			int node = Integer.parseInt(st.nextToken());

			if (command == 1) {
				if (in[node] != 0) {
					System.out.println(IMPOSSIBLE);
					return;
				}

				count[node]++;

				if (count[node] == 1) {
					for (int next : adj[node]) {
						in[next]--;
					}
				}

			} else {
				if (count[node] == 0) {
					System.out.println(IMPOSSIBLE);
					return;
				}

				count[node]--;

				if (count[node] == 0) {
					for (int next : adj[node]) {
						in[next]++;
					}
				}
			}
		}

		System.out.println(POSSIBLE);
	}
}