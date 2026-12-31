import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
	private static int N, M, K;
	private static int[][][] board;
	private static int[][][] prefix;

	private static int getIdx(char x) {
		if (x == 'J') {
			return 0;
		}

		if (x == 'O') {
			return 1;
		}

		return 2;
	}

	private static int getCount(int idx, int sr, int sc, int er, int ec) {
		return prefix[idx][er][ec] - prefix[idx][er][sc - 1] - prefix[idx][sr - 1][ec] + prefix[idx][sr - 1][sc - 1];
	}

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();

		StringTokenizer st;

		st = new StringTokenizer(br.readLine());

		N = Integer.parseInt(st.nextToken());
		M = Integer.parseInt(st.nextToken());
		K = Integer.parseInt(br.readLine());

		board = new int[3][N + 1][M + 1];
		prefix = new int[3][N + 1][M + 1];

		for (int r = 1; r < N + 1; r++) {
			String str = br.readLine();

			for (int c = 1; c < M + 1; c++) {
				char x = str.charAt(c - 1);

				board[getIdx(x)][r][c] = 1;
			}
		}

		for (int i = 0; i < 3; i++) {
			for (int r = 1; r < N + 1; r++) {
				int sum = 0;
				for (int c = 1; c < M + 1; c++) {
					sum += board[i][r][c];

					prefix[i][r][c] = sum + prefix[i][r - 1][c];
				}
			}
		}

		for (int k = 0; k < K; k++) {
			st = new StringTokenizer(br.readLine());
			int sr = Integer.parseInt(st.nextToken());
			int sc = Integer.parseInt(st.nextToken());
			int er = Integer.parseInt(st.nextToken());
			int ec = Integer.parseInt(st.nextToken());

			for (int i = 0; i < 3; i++) {
				sb.append(getCount(i, sr, sc, er, ec)).append(" ");
			}
			sb.append("\n");
		}

		System.out.println(sb.toString());
	}
}