import java.io.*;
import java.util.*;

public class Main {
	private static int N, G, K;
	private static int[][] info;

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		StringTokenizer st;

		st = new StringTokenizer(br.readLine());
		N = Integer.parseInt(st.nextToken());
		G = Integer.parseInt(st.nextToken());
		K = Integer.parseInt(st.nextToken());

		info = new int[N][3];
		for (int i = 0; i < N; i++) {
			st = new StringTokenizer(br.readLine());
			info[i][0] = Integer.parseInt(st.nextToken());
			info[i][1] = Integer.parseInt(st.nextToken());
			info[i][2] = Integer.parseInt(st.nextToken());
		}
		System.out.println(binarySearch());
	}

	private static long binarySearch() {
		long s = 0;
		long e = 2_000_000_000;
		long answer = 0;

		while (s <= e) {
			long mid = s + (e - s) / 2;

			if (check(mid)) {
				answer = mid;
				s = mid + 1;
			} else {
				e = mid - 1;
			}
		}
		return answer;
	}

	private static boolean check(long day) {
		long count = 0L;

		PriorityQueue<Long> pq = new PriorityQueue<>(Collections.reverseOrder());

		for (int i = 0; i < info.length; i++) {
			int S = info[i][0];
			int L = info[i][1];
			int O = info[i][2];

			long sum = S * Math.max(1, day - L);
			count += sum;

			if (O == 1) {
				pq.add(sum);
			}
		}

		int max = K;
		while (!pq.isEmpty() && max-- > 0) {
			count -= pq.poll();
		}
		return count <= G;
	}
}