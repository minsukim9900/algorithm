import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {
	private static final int MAX = 505;

	private static int bfs(int A, int B, int C) {
        int sum = A + B + C;

        if (sum % 3 != 0) {
            return 0;
        }

        boolean[][] visited = new boolean[sum + 1][sum + 1];
        visited[A][B] = true;

        Queue<int[]> q = new ArrayDeque<>();
        q.add(new int[] { A, B, C });

        while (!q.isEmpty()) {
            int[] curr = q.poll();

            if (curr[0] == curr[1] && curr[1] == curr[2]) {
                return 1;
            }

            for (int i = 0; i < 3; i++) {
                for (int j = i + 1; j < 3; j++) {
                    if (curr[i] == curr[j]) {
                        continue;
                    }

                    int[] next = curr.clone();

                    if (curr[i] < curr[j]) {
                        next[i] += curr[i];
                        next[j] -= curr[i];
                    } else {
                        next[i] -= curr[j];
                        next[j] += curr[j];
                    }

                    if (visited[next[0]][next[1]]) {
                        continue;
                    }

                    visited[next[0]][next[1]] = true;
                    q.add(next);
                }
            }
        }

        return 0;
    }

	public static void main(String[] args) throws Exception {

		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;

		st = new StringTokenizer(br.readLine());

		int A = Integer.parseInt(st.nextToken());
		int B = Integer.parseInt(st.nextToken());
		int C = Integer.parseInt(st.nextToken());

		System.out.println(bfs(A, B, C));
	}
}