import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Main {
	private static int N, M;
	private static int[] numsN, numsM;
	private static int[] prefixN, prefixM;

	private static List<Integer> getList(int[] prefix) {
		int len = prefix.length;
		List<Integer> result = new ArrayList<>();

		for (int s = 1; s < len; s++) {
			for (int e = s; e < len; e++) {
				int sum = prefix[e] - prefix[s - 1];

				result.add(sum);
			}
		}

		return result;
	}

	private static int lowerBound(int target, List<Integer> arr) {
		int s = 0;
		int e = arr.size() - 1;
		int answer = arr.size();

		while (s <= e) {
			int mid = s + (e - s) / 2;

			if (arr.get(mid) >= target) {
				answer = mid;
				e = mid - 1;
			} else {
				s = mid + 1;
			}
		}

		return answer;
	}

	private static int upperBound(int target, List<Integer> arr) {
		int s = 0;
		int e = arr.size() - 1;
		int answer = arr.size();

		while (s <= e) {
			int mid = s + (e - s) / 2;

			if (arr.get(mid) > target) {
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

		int T = Integer.parseInt(br.readLine());

		N = Integer.parseInt(br.readLine());
		numsN = new int[N + 1];
		prefixN = new int[N + 1];

		st = new StringTokenizer(br.readLine());
		for (int i = 1; i < N + 1; i++) {
			int num = Integer.parseInt(st.nextToken());

			numsN[i] = num;
			prefixN[i] = prefixN[i - 1] + num;
		}

		M = Integer.parseInt(br.readLine());
		numsM = new int[M + 1];
		prefixM = new int[M + 1];

		st = new StringTokenizer(br.readLine());
		for (int i = 1; i < M + 1; i++) {
			int num = Integer.parseInt(st.nextToken());

			numsM[i] = num;
			prefixM[i] = prefixM[i - 1] + num;
		}

		List<Integer> nSumList = getList(prefixN);
		List<Integer> mSumList = getList(prefixM);

		mSumList.sort((a, b) -> Integer.compare(a, b));

		long answer = 0;

		for (int i = 0; i < nSumList.size(); i++) {
			int A = nSumList.get(i);
			int B = T - A;

			int lowerIdx = lowerBound(B, mSumList);
			int upperIdx = upperBound(B, mSumList);

			answer += (upperIdx - lowerIdx);
		}

		System.out.println(answer);
	}
}