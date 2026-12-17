import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		StringBuilder sb = new StringBuilder();

		st = new StringTokenizer(br.readLine());
		int A = Integer.parseInt(st.nextToken());
		int B = Integer.parseInt(st.nextToken());

		Set<Integer> set = new HashSet<>();

		st = new StringTokenizer(br.readLine());
		for (int a = 0; a < A; a++) {
			int num = Integer.parseInt(st.nextToken());

			set.add(num);
		}

		int count = 0;

		st = new StringTokenizer(br.readLine());

		for (int b = 0; b < B; b++) {
			int num = Integer.parseInt(st.nextToken());

			if (set.contains(num)) {
				count++;
			}
		}

		System.out.println(A - count + B - count);
	}
}