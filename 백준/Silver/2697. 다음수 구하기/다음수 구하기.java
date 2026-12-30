import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Main {
	private static final String END = "BIGGEST";

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();

		StringTokenizer st;

		int T = Integer.parseInt(br.readLine());

		for (int t = 0; t < T; t++) {
			String str = br.readLine();

			char[] x = str.toCharArray();

			int n = x.length;

			boolean flag = false;
			int min = 0;
			int changeA = 0;
			int changeB = 0;

			for (int i = n - 2; i >= 0; i--) {
				min = 10;
				changeA = i;

				int numA = x[i] - '0';

				for (int j = i + 1; j < n; j++) {
					int numB = x[j] - '0';

					if (numA < numB) {
						min = Math.min(min, numB);
						changeB = j;
						flag = true;
					}
				}

				if (flag) {
					break;
				}
			}

			if (!flag) {
				sb.append(END).append("\n");
			} else {

				for (int i = 0; i < changeA; i++) {
					sb.append(x[i]);
				}

				sb.append(min);

				List<Integer> arr = new ArrayList<>();

				for (int i = changeA; i < n; i++) {
					if (i == changeB) {
						continue;
					}

					arr.add(x[i] - '0');
				}

				arr.sort(null);

				for (int i = 0; i < arr.size(); i++) {
					sb.append(arr.get(i));
				}

				sb.append("\n");
			}
		}

		System.out.println(sb.toString());
	}
}