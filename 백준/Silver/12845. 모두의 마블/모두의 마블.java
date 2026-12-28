import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();

		StringTokenizer st;

		int N = Integer.parseInt(br.readLine());

		int[] nums = new int[N];

		st = new StringTokenizer(br.readLine());

		for (int i = 0; i < N; i++) {
			int num = Integer.parseInt(st.nextToken());

			nums[i] = num;
		}

		Arrays.sort(nums);

		int answer = 0;

		for (int i = N - 2; i >= 0; i--) {
			answer += nums[N - 1] + nums[i];
		}

		System.out.println(answer);
	}
}