import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.StringTokenizer;

public class Main {

    private static int getNum(List<Integer> arr) {
        int result = 0;

        for (int num : arr) {
            result = result * 10 + num;
        }

        return result;
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));

        StringBuilder sb = new StringBuilder();

        while (true) {
            StringTokenizer st = new StringTokenizer(br.readLine());

            int N = Integer.parseInt(st.nextToken());

            if (N == 0) {
                break;
            }

            int[] nums = new int[N];

            for (int i = 0; i < N; i++) {
                nums[i] = Integer.parseInt(st.nextToken());
            }

            Arrays.sort(nums);

            List<Integer>[] arr = new ArrayList[2];

            for (int i = 0; i < 2; i++) {
                arr[i] = new ArrayList<>();
            }

            int first = 0;

            while (nums[first] == 0) {
                first++;
            }

            arr[0].add(nums[first]);
            arr[1].add(nums[first + 1]);

            int idx = 0;

            for (int i = 0; i < first; i++) {
                arr[idx % 2].add(0);
                idx++;
            }

            for (int i = first + 2; i < N; i++) {
                arr[idx % 2].add(nums[i]);
                idx++;
            }

            int sumA = getNum(arr[0]);
            int sumB = getNum(arr[1]);

            sb.append(sumA + sumB).append('\n');
        }

        System.out.print(sb);
    }
}