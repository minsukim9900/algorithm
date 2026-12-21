import java.io.*;
import java.util.*;

public class Main {
    static int N;
    static long S;
    static int[] arr;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        S = Long.parseLong(st.nextToken());

        arr = new int[N];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) arr[i] = Integer.parseInt(st.nextToken());

        int mid = N / 2;

        ArrayList<Long> left = new ArrayList<>();
        ArrayList<Long> right = new ArrayList<>();
        genSums(0, mid, 0L, left);
        genSums(mid, N, 0L, right);

        Collections.sort(left);
        Collections.sort(right);

        long answer = countPairs(left, right, S);

        if (S == 0) answer--;

        System.out.println(answer);
    }

    private static void genSums(int start, int end, long cur, ArrayList<Long> out) {
        if (start == end) {
            out.add(cur);
            return;
        }
        genSums(start + 1, end, cur, out);
        genSums(start + 1, end, cur + arr[start], out);
    }

    private static long countPairs(List<Long> A, List<Long> B, long target) {
        int i = 0;
        int j = B.size() - 1;
        long cnt = 0;

        while (i < A.size() && j >= 0) {
            long sum = A.get(i) + B.get(j);
            if (sum == target) {
                long a = A.get(i);
                long b = B.get(j);
                long c1 = 0, c2 = 0;
                while (i < A.size() && A.get(i) == a) { c1++; i++; }
                while (j >= 0 && B.get(j) == b) { c2++; j--; }
                cnt += c1 * c2;
            } else if (sum < target) {
                i++;
            } else {
                j--;
            }
        }
        return cnt;
    }
}