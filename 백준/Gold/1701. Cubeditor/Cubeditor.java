import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

	private static int[] createFailure(String pattern) {
		int patternLen = pattern.length() - 1;
		int[] failure = new int[patternLen + 1];

		failure[0] = -1;

		int matchedLen = -1;

		for (int patternIdx = 1; patternIdx <= patternLen; patternIdx++) {

			while (matchedLen >= 0 && pattern.charAt(patternIdx) != pattern.charAt(matchedLen + 1)) {
				matchedLen = failure[matchedLen];
			}

			failure[patternIdx] = ++matchedLen;
		}

		return failure;
	}

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		StringTokenizer st;

		String str = br.readLine();
		int answer = 0;

		for (int c = 0; c < str.length(); c++) {
			String text = "#" + str.substring(c);

			int[] failure = createFailure(text);

			for (int i = 1; i < failure.length; i++) {
				answer = Math.max(answer, failure[i]);
			}
		}

		System.out.println(answer);
	}
}