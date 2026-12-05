import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.List;
import java.util.StringTokenizer;

public class Main {
	private static int N, zeroCount;
	private static int[] nums;
	private static List<Integer> positive, negative;
	private static List<Integer> prefixPositive, prefixNegative;

	private static int lowerBound(int target, int s) {
		int answer = N;

		int e = N - 1;

		while (s <= e) {
			int mid = s + (e - s) / 2;

			if (nums[mid] >= target) {
				answer = mid;
				e = mid - 1;
			} else {
				s = mid + 1;
			}
		}

		return answer;
	}

	private static int upperBound(int target, int s) {
		int answer = N;

		int e = N - 1;

		while (s <= e) {
			int mid = s + (e - s) / 2;

			if (nums[mid] > target) {
				answer = mid;
				e = mid - 1;
			} else {
				s = mid + 1;
			}
		}

		return answer;
	}

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		StringTokenizer st;

		N = Integer.parseInt(br.readLine());

		nums = new int[N];

		st = new StringTokenizer(br.readLine());

		for (int i = 0; i < N; i++) {
			int num = Integer.parseInt(st.nextToken());

			nums[i] = num;
		}

		Arrays.sort(nums);

		long answer = 0L;

		for (int i = 0; i < N - 2; i++) {
			for (int j = i + 1; j < N - 1; j++) {
				int target = -(nums[i] + nums[j]);

				answer += upperBound(target, j + 1) - lowerBound(target, j + 1);
			}
		}

		System.out.println(answer);
	}
}