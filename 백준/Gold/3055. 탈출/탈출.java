import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {
	private static int R, C;
	private static char[][] board;

	private static final int[][] DELTA = { { -1, 0 }, { 1, 0 }, { 0, -1 }, { 0, 1 } };

	private static boolean isRange(int r, int c) {
		return r >= 0 && r < R && c >= 0 && c < C;
	}

	private static int bfs(int sr, int sc, int er, int ec, List<int[]> water) {
		Queue<int[]> q = new ArrayDeque<>();

		for (int[] loc : water) {
			q.add(new int[] { loc[0], loc[1], 1 });
		}

		q.add(new int[] { sr, sc, 0, 0 });

		while (!q.isEmpty()) {
			int[] curr = q.poll();

			int r = curr[0];
			int c = curr[1];

			int state = curr[2];

			if (r == er && c == ec && state == 0) {
				return curr[3];
			}

			for (int i = 0; i < 4; i++) {
				int nr = r + DELTA[i][0];
				int nc = c + DELTA[i][1];

				if (!isRange(nr, nc)) {
					continue;
				}

				if (state == 0 && (board[nr][nc] == '.' || board[nr][nc] == 'D')) {
					board[nr][nc] = 'x';
					q.add(new int[] { nr, nc, state, curr[3] + 1 });
				} else if (state == 1 && board[nr][nc] == '.') {
					board[nr][nc] = '*';
					q.add(new int[] { nr, nc, state });
				}
			}
		}

		return -1;
	}

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		StringBuilder sb = new StringBuilder();

		st = new StringTokenizer(br.readLine());
		R = Integer.parseInt(st.nextToken());
		C = Integer.parseInt(st.nextToken());

		board = new char[R][C];

		List<int[]> water = new ArrayList<>();
		int sr = 0;
		int sc = 0;
		int er = 0;
		int ec = 0;

		for (int r = 0; r < R; r++) {
			String str = br.readLine();

			for (int c = 0; c < C; c++) {
				char x = str.charAt(c);

				if (x == '*') {
					water.add(new int[] { r, c });
				} else if (x == 'S') {
					sr = r;
					sc = c;
					x = '.';
				} else if (x == 'D') {
					er = r;
					ec = c;
				}

				board[r][c] = x;
			}
		}

		int result = bfs(sr, sc, er, ec, water);

		System.out.println(result == -1 ? "KAKTUS" : result);
	}
}