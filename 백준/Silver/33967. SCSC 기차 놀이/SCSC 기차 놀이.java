import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {
	private static int N, M;
	private static int[][] board;
	private static int[][][] info = new int[100][][];

	private static final int[][] DELTA = { { -1, 0 }, { 1, 0 }, { 0, -1 }, { 0, 1 } };

	static {
		info['5'] = new int[][] { { 1, 1, 1 }, { 1, 0, 0 }, { 1, 1, 1 }, { 0, 0, 1 }, { 1, 1, 1 } };
		info['['] = new int[][] { { 1, 1, 1 }, { 1, 0, 0 }, { 1, 0, 0 }, { 1, 0, 0 }, { 1, 1, 1 } };
		info['2'] = new int[][] { { 1, 1, 1 }, { 0, 0, 1 }, { 1, 1, 1 }, { 1, 0, 0 }, { 1, 1, 1 } };
		info[']'] = new int[][] { { 1, 1, 1 }, { 0, 0, 1 }, { 0, 0, 1 }, { 0, 0, 1 }, { 1, 1, 1 } };
	}

	private static boolean isRnage(int r, int c) {
		return r >= 0 && r < 5 && c >= 0 && c < M;
	}

	private static void bfs(int sr, int sc, boolean[][] visited) {
		Queue<int[]> q = new ArrayDeque<>();
		q.add(new int[] { sr, sc });
		visited[sr][sc] = true;

		while (!q.isEmpty()) {
			int[] curr = q.poll();

			int r = curr[0];
			int c = curr[1];

			for (int i = 0; i < 4; i++) {
				int nr = r + DELTA[i][0];
				int nc = c + DELTA[i][1];

				if (isRnage(nr, nc) && !visited[nr][nc] && board[nr][nc] == 0) {
					visited[nr][nc] = true;
					q.add(new int[] { nr, nc });
				}
			}
		}
	}

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();

		StringTokenizer st;

		N = Integer.parseInt(br.readLine());
		M = N * 3;

		board = new int[5][M];

		char[] x = br.readLine().toCharArray();

		for (int i = 0; i < N; i++) {
			int sc = i * 3;
			int[][] buffer = info[x[i]];
			for (int r = 0; r < 5; r++) {
				for (int c = sc; c < sc + 3; c++) {
					board[r][c] = buffer[r][c - sc];
				}
			}
		}
		boolean[][] visited = new boolean[5][M];
		int count = 0;

		for (int r = 0; r < 5; r++) {
			for (int c = 0; c < M; c++) {
				if (board[r][c] == 0 && !visited[r][c]) {
					count++;
					bfs(r, c, visited);
				}
			}
		}

		System.out.println(count);
	}
}