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

		char[] buffer = br.readLine().toCharArray();

		int bCount = 0;
		int rCount = 0;

		for (int i = 0; i < N; i++) {
			if (i > 0 && buffer[i] == buffer[i - 1]) {
				continue;
			}

			char color = buffer[i];

			if (color == 'B') {
				bCount++;
			} else {
				rCount++;
			}
		}

		System.out.println(Math.min(rCount, bCount) + 1);
	}
}