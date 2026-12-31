import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();

		StringTokenizer st;

		st = new StringTokenizer(br.readLine());

		int N = Integer.parseInt(st.nextToken());
		int K = Integer.parseInt(st.nextToken());
		char[] buffer = br.readLine().toCharArray();

		int answer = 0;

		for (int i = 0; i < N; i++) {
			char state = buffer[i];

			if (state == 'P') {
				int s = Math.max(i - K, 0);
				int e = Math.min(N - 1, i + K);

				for (int j = s; j < e + 1; j++) {
					if (buffer[j] == 'H') {
						answer++;
						buffer[j] = 'X';
						break;
					}
				}
			}
		}

		System.out.println(answer);
	}
}