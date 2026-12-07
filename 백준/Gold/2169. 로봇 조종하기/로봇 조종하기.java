import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
	private static int N, M;
	private static int[][] board, dist;

	private static final int MIN = -1_000_000_000;
	private static final int[][] DELTA = { { 1, 0 }, { 0, -1 }, { 0, 1 } };

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		StringTokenizer st;

		st = new StringTokenizer(br.readLine());

		N = Integer.parseInt(st.nextToken());
		M = Integer.parseInt(st.nextToken());

		board = new int[N][M];
		dist = new int[N][M];

		for (int r = 0; r < N; r++) {
			Arrays.fill(dist[r], MIN);

			st = new StringTokenizer(br.readLine());
			for (int c = 0; c < M; c++) {
				int num = Integer.parseInt(st.nextToken());

				board[r][c] = num;
			}
		}

		dist[0][0] = board[0][0];

		for (int c = 1; c < M; c++) {
			dist[0][c] = dist[0][c - 1] + board[0][c];
		}

		int[] left = new int[M];
		int[] right = new int[M];

		for (int r = 1; r < N; r++) {
			left[0] = dist[r - 1][0] + board[r][0];

			for (int c = 1; c < M; c++) {
				left[c] = Math.max(dist[r - 1][c], left[c - 1]) + board[r][c];
			}

			right[M - 1] = dist[r - 1][M - 1] + board[r][M - 1];

			for (int c = M - 2; c >= 0; c--) {
				right[c] = Math.max(dist[r - 1][c], right[c + 1]) + board[r][c];
			}

			for (int c = 0; c < M; c++) {
				dist[r][c] = Math.max(left[c], right[c]);
			}
		}

		System.out.println(dist[N - 1][M - 1]);
	}
}