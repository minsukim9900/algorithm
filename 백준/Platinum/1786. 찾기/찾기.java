import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Main {

	private static int[] createFailure(String pattern) {
		int patternLen = pattern.length();
		int[] failure = new int[patternLen];

		failure[0] = -1;

		int matchedLen = -1;

		for (int patternIdx = 1; patternIdx < patternLen; patternIdx++) {

			while (matchedLen >= 0 && pattern.charAt(patternIdx) != pattern.charAt(matchedLen + 1)) {
				matchedLen = failure[matchedLen];
			}

			failure[patternIdx] = ++matchedLen;
		}

		return failure;
	}

	private static List<Integer> search(String text, String pattern, int[] failure) {
		List<Integer> positions = new ArrayList<>();

		int matchedLen = 0;
		int textLen = text.length() - 1;
		int patternLen = pattern.length() - 1;

		for (int textIdx = 1; textIdx <= textLen; textIdx++) {

			while (matchedLen >= 0 && text.charAt(textIdx) != pattern.charAt(matchedLen + 1)) {
				matchedLen = failure[matchedLen];
			}

			matchedLen++;

			if (matchedLen == patternLen) {
				int startPosition = textIdx - patternLen + 1;

				positions.add(startPosition);

				matchedLen = failure[matchedLen];
			}
		}

		return positions;
	}

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		StringTokenizer st;

		String text = "#" + br.readLine();
		String pattern = "#" + br.readLine();

		int[] failure = createFailure(pattern);

		List<Integer> positions = search(text, pattern, failure);

		sb.append(positions.size()).append("\n");

		for (int position : positions) {
			sb.append(position).append(" ");
		}

		System.out.println(sb.toString());
	}
}