import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();

		StringTokenizer st;

		int N = Integer.parseInt(br.readLine());

		int[] after = new int[N];

		st = new StringTokenizer(br.readLine());
		for (int i = 0; i < N; i++) {
			after[i] = Integer.parseInt(st.nextToken());
		}

		int[] before = new int[N];

		int answer = 0;

		for (int i = 0; i < N; i++) {
			if (after[i] == before[i]) {
				continue;
			}

			answer++;

			int end = Math.min(N, i + 3);
			for (int j = i; j < end; j++) {
				before[j] ^= 1;
			}
		}

		System.out.println(answer);
	}
}