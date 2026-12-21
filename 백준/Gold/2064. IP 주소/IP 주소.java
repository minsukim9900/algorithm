import java.io.*;
import java.util.*;

public class Main {
	private static int N;

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;

		N = Integer.parseInt(br.readLine());
		String[][] info = new String[N][];

		int minIp = Integer.MAX_VALUE;
		int maxIp = Integer.MIN_VALUE;

		for (int i = 0; i < N; i++) {
			info[i] = br.readLine().split("\\.");
			int ip = ipToInt(info[i]);
			minIp = Math.min(minIp, ip);
			maxIp = Math.max(maxIp, ip);
		}


		int len = leadingZeros(minIp ^ maxIp);
		int mask = (len == 0) ? 0 : (-1 << (32 - len));
		int network = minIp & mask;
		
		System.out.println(changeIp(network));
		System.out.println(changeIp(mask));
		
	}

	private static String changeIp(int ip) {
		int byte_mask = 255;
		int a = (ip >> 24) & byte_mask;
		int b = (ip >> 16) & byte_mask;
		int c = (ip >> 8) & byte_mask;
		int d = ip & byte_mask;

		return (a + "." + b + "." + c + "." + d);
	}

	private static int ipToInt(String[] x) {
		int ip = Integer.parseInt(x[0]);

		for (int i = 0; i < 3; i++) {
			ip = (ip << 8) | Integer.parseInt(x[i + 1]);
		}
		return ip;
	}

	private static int leadingZeros(int x) {
		if (x == 0)
			return 32;

		int count = 0;
		int mask = 1 << 31;
		while ((x & mask) == 0) {
			count++;
			x <<= 1;
		}
		return count;
	}
}