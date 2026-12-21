import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

	private static int A, B, N, M;
	private static int[][] robots;
	private static int[][] board;

	private static final int[][] DELTA = { { 1, 0 }, { 0, 1 }, { -1, 0 }, { 0, -1 } };

	private static boolean isRange(int r, int c) {
		return r >= 0 && r < B && c >= 0 && c < A;
	}

	private static int getDir(char dirInfo) {
		switch (dirInfo) {
		case 'N':
			return 0;
		case 'E':
			return 1;
		case 'S':
			return 2;
		default:
			return 3;
		}
	}

	private static void changeDir(int robot, int dir, int count) {
		robots[robot][2] = (robots[robot][2] + 4 + (dir * (count % 4))) % 4;
	}

	private static String simulate(int robot, int count) {
		String X = String.valueOf(robot);
		String Y = "the wall";

		int r = robots[robot][0];
		int c = robots[robot][1];
		int dir = robots[robot][2];

		for (int i = 0; i < count; i++) {
			board[r][c] = 0;

			r += DELTA[dir][0];
			c += DELTA[dir][1];

			if (!isRange(r, c)) {
				return "Robot " + X + " crashes into " + Y;
			}

			if (board[r][c] > 0) {
				Y = String.valueOf(board[r][c]);
				return "Robot " + X + " crashes into robot " + Y;
			}

			board[r][c] = robot;
		}

		robots[robot][0] = r;
		robots[robot][1] = c;

		return null;
	}

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		StringTokenizer st;

		st = new StringTokenizer(br.readLine());
		A = Integer.parseInt(st.nextToken());
		B = Integer.parseInt(st.nextToken());

		board = new int[B][A];

		st = new StringTokenizer(br.readLine());
		N = Integer.parseInt(st.nextToken());
		M = Integer.parseInt(st.nextToken());

		robots = new int[N + 1][3];

		for (int robot = 1; robot < N + 1; robot++) {
			st = new StringTokenizer(br.readLine());

			int x = Integer.parseInt(st.nextToken()) - 1;
			int y = Integer.parseInt(st.nextToken()) - 1;
			char dirInfo = st.nextToken().charAt(0);

			board[y][x] = robot;
			robots[robot][0] = y;
			robots[robot][1] = x;
			robots[robot][2] = getDir(dirInfo);
		}

		for (int i = 0; i < M; i++) {
			st = new StringTokenizer(br.readLine());

			int robot = Integer.parseInt(st.nextToken());
			char commandInfo = st.nextToken().charAt(0);
			int count = Integer.parseInt(st.nextToken());

			if (commandInfo == 'R') {
				changeDir(robot, 1, count);
			} else if (commandInfo == 'L') {
				changeDir(robot, -1, count);
			} else {
				String state = simulate(robot, count);

				if (state != null) {
					System.out.println(state);
					return;
				}
			}
		}

		System.out.println("OK");
	}
}
