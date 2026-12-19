import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
	private static final long WHITE = 85;
	private static final long BLACK = 170;

	private static long[] nums;
	private static int N, M;

	public static void main(String[] args) throws Exception {

		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;

		st = new StringTokenizer(br.readLine());
		N = Integer.parseInt(st.nextToken());
		M = Integer.parseInt(st.nextToken());

		nums = new long[N];

		for (int r = 0; r < N; r++) {
			String str = br.readLine();
			long sum = 0;

			for (int c = 0; c < M; c++) {
				sum <<= 1;
				long num = str.charAt(c) == 'W' ? 0L : 1L;
				sum |= num;
			}

			nums[r] = sum;
		}

		long mask = (1L << 8) - 1;
		int answer = Integer.MAX_VALUE;

		for (int c = 0; c <= M - 8; c++) {
			int resize = M - 8 - c;
			long temp = mask << resize;

			for (int r = 0; r <= N - 8; r++) {
				int count = 0;

				for (int i = 0; i < 8; i++) {
					long check = i % 2 == 0 ? WHITE : BLACK;
					long masking = nums[r + i] & temp;

					check <<= resize;

					count += Long.bitCount(check ^ masking);
				}

				answer = Math.min(answer, Math.min(count, 64 - count));
			}
		}

		System.out.println(answer);
	}
}