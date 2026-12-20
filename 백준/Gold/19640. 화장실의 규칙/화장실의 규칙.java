import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {
	private static int N, M, K;
	private static Queue<int[]>[] line;

	private static int simulate() {
		int count = 0;

		PriorityQueue<int[]> pq = new PriorityQueue<>(
				(a, b) -> a[1] == b[1] ? a[2] == b[2] ? Integer.compare(a[3], b[3]) : Integer.compare(b[2], a[2])
						: Integer.compare(b[1], a[1]));

		for (int lineIdx = 0; lineIdx < M; lineIdx++) {
			if (line[lineIdx].isEmpty()) {
				continue;
			}

			int[] curr = line[lineIdx].poll();

			int idx = curr[0];
			int d = curr[1];
			int h = curr[2];

			pq.add(new int[] { idx, d, h, lineIdx });
		}

		while (!pq.isEmpty()) {

			int[] curr = pq.poll();
			int idx = curr[0];
			int d = curr[1];
			int h = curr[2];
			int lineIdx = curr[3];

			if (idx == K) {
				return count;
			}

			count++;

			if (!line[lineIdx].isEmpty()) {
				int[] next = line[lineIdx].poll();

				pq.add(new int[] { next[0], next[1], next[2], lineIdx });
			}
		}

		return -1;
	}

	public static void main(String[] args) throws Exception {

		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;

		st = new StringTokenizer(br.readLine());
		N = Integer.parseInt(st.nextToken());
		M = Integer.parseInt(st.nextToken());
		K = Integer.parseInt(st.nextToken());

		line = new ArrayDeque[M];

		for (int i = 0; i < M; i++) {
			line[i] = new ArrayDeque<>();
		}

		for (int idx = 0; idx < N; idx++) {
			st = new StringTokenizer(br.readLine());

			int d = Integer.parseInt(st.nextToken());
			int h = Integer.parseInt(st.nextToken());

			line[idx % M].add(new int[] { idx, d, h });
		}

		System.out.println(simulate());
	}
}