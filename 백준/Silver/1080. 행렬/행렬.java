import java.io.*;
import java.util.*;

public class Main {
	private static int N, M;
	private static int[][][] board;

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;

		st = new StringTokenizer(br.readLine());
		N = Integer.parseInt(st.nextToken());
		M = Integer.parseInt(st.nextToken());

		board = new int[2][N][M];

		for (int i = 0; i < 2; i++) {
			for (int r = 0; r < N; r++) {
				String str = br.readLine();
				for (int c = 0; c < M; c++) {
					board[i][r][c] = str.charAt(c) - '0';
				}
			}
		}
		System.out.println(simulate());
	}

	private static int simulate() {
		int result = 0;

		if (N < 3 || M < 3) {
			if (!check()) {
				return -1;
			}
		}

		for (int r = 0; r < N - 2; r++) {
			for (int c = 0; c < M - 2; c++) {
				if (board[0][r][c] != board[1][r][c]) {
					change(r, c);
					result++;
				}
			}
		}
		return check() ? result : -1;
	}

	private static boolean check() {
		for (int r = 0; r < N; r++) {
			for (int c = 0; c < M; c++) {
				if (board[0][r][c] != board[1][r][c])
					return false;
			}
		}
		return true;
	}

	private static void change(int sr, int sc) {
		for (int r = sr; r < sr + 3; r++) {
			for (int c = sc; c < sc + 3; c++) {
				board[0][r][c] ^= 1;
			}
		}
	}

}
