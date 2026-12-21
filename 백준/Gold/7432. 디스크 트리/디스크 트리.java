import java.io.*;
import java.util.*;

public class Main {
	private static int N;

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		StringTokenizer st;

		N = Integer.parseInt(br.readLine());

		Trie root = new Trie();

		for (int i = 0; i < N; i++) {
			String[] str = br.readLine().split("\\\\");
			Trie curr = root;

			for (String x : str) {
				if (!curr.next.containsKey(x)) {
					curr.next.put(x, new Trie());
				}

				curr = curr.next.get(x);
			}
		}

		for (String str : root.next.keySet()) {
			StringBuilder buffer = new StringBuilder();
			dfs(str, root.next.get(str), buffer, 0);
			sb.append(buffer.toString());
		}
		System.out.println(sb.toString());
	}

	private static void dfs(String key, Trie node, StringBuilder buffer, int count) {
		for (int i = 0; i < count; i++) {
			buffer.append(" ");
		}
		buffer.append(key).append("\n");

		for (String nextKey : node.next.keySet()) {
			dfs(nextKey, node.next.get(nextKey), buffer, count + 1);
		}
	}

	private static class Trie {
		TreeMap<String, Trie> next;

		public Trie() {
			this.next = new TreeMap<>((a, b) -> a.compareTo(b));
		}
	}
}