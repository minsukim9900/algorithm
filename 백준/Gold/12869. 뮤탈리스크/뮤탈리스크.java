import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {
	private static int N;
	private static int[] hp;

	private static List<Integer>[] adj;

	private static final int[][] DAMAGE = { { 9, 3, 1 }, { 9, 1, 3 }, { 3, 9, 1 }, { 3, 1, 9 }, { 1, 9, 3 },
			{ 1, 3, 9 } };

	private static int bfs() {
		Queue<int[]> q = new ArrayDeque<>();
		boolean[][][] visited = new boolean[61][61][61];

		visited[hp[0]][hp[1]][hp[2]] = true;
		q.add(new int[] { hp[0], hp[1], hp[2], 0 });

		while (!q.isEmpty()) {
			int[] curr = q.poll();

			int a = curr[0];
			int b = curr[1];
			int c = curr[2];
			int count = curr[3];

			if (a + b + c == 0) {
				return count;
			}

			for (int[] d : DAMAGE) {
				int na = Math.max(0, a - d[0]);
				int nb = Math.max(0, b - d[1]);
				int nc = Math.max(0, c - d[2]);

				if (visited[na][nb][nc]) {
					continue;
				}

				visited[na][nb][nc] = true;
				q.add(new int[] { na, nb, nc, count + 1 });
			}
		}

		return -1;
	}

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;

		N = Integer.parseInt(br.readLine());
		hp = new int[3];

		st = new StringTokenizer(br.readLine());

		for (int i = 0; i < N; i++) {
			hp[i] = Integer.parseInt(st.nextToken());
		}

		System.out.println(bfs());
	}
}