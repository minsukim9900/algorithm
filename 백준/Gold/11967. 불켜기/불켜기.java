import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {
	private static int N, M;

	private static List<int[]>[][] board;

	private static final int[][] DELTA = { { -1, 0 }, { 1, 0 }, { 0, -1 }, { 0, 1 } };

	private static boolean isRange(int r, int c) {
		return r > 0 && c > 0 && r < N + 1 && c < N + 1;
	}

	private static int bfs() {
		Queue<int[]> q = new ArrayDeque<>();

		boolean[][] visited = new boolean[N + 1][N + 1];
		boolean[][] isLight = new boolean[N + 1][N + 1];

		visited[1][1] = true;
		isLight[1][1] = true;

		q.add(new int[] { 1, 1 });

		int count = 1;

		while (!q.isEmpty()) {
			int[] curr = q.poll();

			int r = curr[0];
			int c = curr[1];

			for (int[] room : board[r][c]) {
				int nr = room[0];
				int nc = room[1];

				if (isLight[nr][nc]) {
					continue;
				}

				isLight[nr][nc] = true;
				count++;

				for (int i = 0; i < 4; i++) {
					int ar = nr + DELTA[i][0];
					int ac = nc + DELTA[i][1];

					if (isRange(ar, ac) && visited[ar][ac]) {
						visited[nr][nc] = true;
						q.add(new int[] { nr, nc });
						break;
					}
				}
			}

			for (int i = 0; i < 4; i++) {
				int nr = r + DELTA[i][0];
				int nc = c + DELTA[i][1];

				if (isRange(nr, nc) && !visited[nr][nc] && isLight[nr][nc]) {
					visited[nr][nc] = true;
					q.add(new int[] { nr, nc });
				}
			}
		}

		return count;
	}

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;

		st = new StringTokenizer(br.readLine());
		N = Integer.parseInt(st.nextToken());
		M = Integer.parseInt(st.nextToken());

		board = new ArrayList[N + 1][N + 1];

		for (int r = 1; r < N + 1; r++) {
			for (int c = 1; c < N + 1; c++) {
				board[r][c] = new ArrayList<>();
			}
		}

		for (int i = 0; i < M; i++) {
			st = new StringTokenizer(br.readLine());

			int x = Integer.parseInt(st.nextToken());
			int y = Integer.parseInt(st.nextToken());
			int a = Integer.parseInt(st.nextToken());
			int b = Integer.parseInt(st.nextToken());

			board[x][y].add(new int[] { a, b });
		}

		System.out.println(bfs());

	}
}