import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {
	private static int R, C;
	private static char[][] board;

	private static final int[][] DELTA = { { -1, 0 }, { 1, 0 }, { 0, -1 }, { 0, 1 } };

	private static int getDeltaIndex(char x) {
		if (x == 'U') {
			return 0;
		}

		if (x == 'D') {
			return 1;
		}

		if (x == 'L') {
			return 2;
		}

		return 3;
	}

	private static boolean isRange(int r, int c) {
		return r >= 0 && r < R && c >= 0 && c < C;
	}

	private static void bfs(int sr, int sc, char[][] result) {
		Queue<int[]> q = new ArrayDeque<>();
		q.add(new int[] { sr, sc });
		result[sr][sc] = '.';

		while (!q.isEmpty()) {
			int[] curr = q.poll();

			int r = curr[0];
			int c = curr[1];

			for (int d = 0; d < 4; d++) {
				int nr = r + DELTA[d][0];
				int nc = c + DELTA[d][1];

				if (isRange(nr, nc) && result[nr][nc] == '#' && board[nr][nc] == board[sr][sc]) {
					result[nr][nc] = '.';
					q.add(new int[] { nr, nc });
				}
			}
		}
	}

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		StringBuilder sb = new StringBuilder();

		st = new StringTokenizer(br.readLine());
		R = Integer.parseInt(st.nextToken());
		C = Integer.parseInt(st.nextToken());

		board = new char[R][C];

		for (int r = 0; r < R; r++) {
			board[r] = br.readLine().toCharArray();
		}

		st = new StringTokenizer(br.readLine());
		int sr = Integer.parseInt(st.nextToken()) - 1;
		int sc = Integer.parseInt(st.nextToken()) - 1;

		char[] commands = br.readLine().toCharArray();
		char[][] result = new char[R][C];

		for (int r = 0; r < R; r++) {
			Arrays.fill(result[r], '#');
		}

		for (int i = 0; i < commands.length; i++) {
			char command = commands[i];

			if (command == 'W') {
				if (result[sr][sc] == '.') {
					continue;
				}

				bfs(sr, sc, result);
			} else {
				int[] d = DELTA[getDeltaIndex(command)];

				sr += d[0];
				sc += d[1];
			}
		}

		result[sr][sc] = '.';

		for (int d = 0; d < 4; d++) {
			int nr = sr + DELTA[d][0];
			int nc = sc + DELTA[d][1];

			if (isRange(nr, nc)) {
				result[nr][nc] = '.';
			}
		}

		for (int r = 0; r < R; r++) {
			for (int c = 0; c < C; c++) {
				sb.append(result[r][c]);
			}
			sb.append("\n");
		}

		System.out.println(sb.toString());
	}
}