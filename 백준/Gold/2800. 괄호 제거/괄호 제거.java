import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
import java.util.StringTokenizer;
import java.util.TreeSet;

public class Main {
	private static int N;
	private static char[] sequence;
	private static List<int[]> arr;

	private static TreeSet<String> results;

	private static void dfs(int depth, int visited, boolean[] check) {
		if (depth == N) {
			if (visited != 0) {
				StringBuilder sb = new StringBuilder();

				for (int i = 0; i < sequence.length; i++) {
					if (check[i]) {
						continue;
					}
					sb.append(sequence[i]);
				}

				results.add(sb.toString());
			}
			return;
		}

		dfs(depth + 1, visited, check);

		int[] info = arr.get(depth);
		check[info[0]] = true;
		check[info[1]] = true;

		dfs(depth + 1, visited | (1 << depth), check);
		check[info[0]] = false;
		check[info[1]] = false;
	}

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		StringBuilder sb = new StringBuilder();

		sequence = br.readLine().toCharArray();

		Stack<Integer> stack = new Stack<>();

		arr = new ArrayList<>();

		for (int i = 0; i < sequence.length; i++) {
			char c = sequence[i];

			if (c == '(') {
				stack.push(i);
			} else if (c == ')') {
				int sIdx = stack.pop();
				int eIdx = i;

				arr.add(new int[] { sIdx, eIdx });
			}
		}

		N = arr.size();
		results = new TreeSet<>((a, b) -> a.compareTo(b));
		dfs(0, 0, new boolean[sequence.length]);

		int size = results.size();
		for (int i = 0; i < size; i++) {
			sb.append(results.pollFirst()).append("\n");
		}

		System.out.println(sb.toString());
	}
}