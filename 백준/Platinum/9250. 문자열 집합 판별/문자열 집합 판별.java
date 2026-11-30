import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;

public class Main {

    private static final Node ROOT = new Node();

    static class Node {
        Node[] children = new Node[26];
        Node fail;
        boolean isEnd;
    }

    private static void insert(String str) {
        Node curr = ROOT;

        for (int i = 0; i < str.length(); i++) {
            int idx = str.charAt(i) - 'a';

            if (curr.children[idx] == null) {
                curr.children[idx] = new Node();
            }

            curr = curr.children[idx];
        }

        curr.isEnd = true;
    }

    private static void buildFailure() {
        Queue<Node> q = new ArrayDeque<>();

        ROOT.fail = ROOT;
        q.add(ROOT);

        while (!q.isEmpty()) {
            Node curr = q.poll();

            for (int i = 0; i < 26; i++) {
                Node next = curr.children[i];

                if (next == null) {
                    continue;
                }

                if (curr == ROOT) {
                    next.fail = ROOT;
                } else {
                    Node fail = curr.fail;

                    while (fail != ROOT && fail.children[i] == null) {
                        fail = fail.fail;
                    }

                    if (fail.children[i] != null) {
                        fail = fail.children[i];
                    }

                    next.fail = fail;
                }

                if (next.fail.isEnd) {
                    next.isEnd = true;
                }

                q.add(next);
            }
        }
    }

    private static boolean search(String str) {
        Node curr = ROOT;

        for (int i = 0; i < str.length(); i++) {
            int idx = str.charAt(i) - 'a';

            while (curr != ROOT && curr.children[idx] == null) {
                curr = curr.fail;
            }

            if (curr.children[idx] != null) {
                curr = curr.children[idx];
            }

            if (curr.isEnd) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int N = Integer.parseInt(br.readLine());

        for (int i = 0; i < N; i++) {
            insert(br.readLine());
        }

        buildFailure();

        int Q = Integer.parseInt(br.readLine());

        for (int i = 0; i < Q; i++) {
            sb.append(search(br.readLine()) ? "YES" : "NO")
              .append('\n');
        }

        System.out.print(sb);
    }
}