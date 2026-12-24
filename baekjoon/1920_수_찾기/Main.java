import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();


		int n = Integer.parseInt(br.readLine());
		int[] arr = new int[n];
		StringTokenizer st = new StringTokenizer(br.readLine());
		for (int i = 0; i < n; i++) {
			arr[i] = Integer.parseInt(st.nextToken());
		}

		int m = Integer.parseInt(br.readLine());
		int[] arr2 = new int[m];
		StringTokenizer st2 = new StringTokenizer(br.readLine());
		for (int i = 0; i < m; i++) {
			arr2[i] = Integer.parseInt(st2.nextToken());
		}

		Arrays.sort(arr);
		for (int num : arr2) {
			int idx = Arrays.binarySearch(arr, num);
			sb.append(idx >= 0 ? 1 : 0).append("\n");
		}
		System.out.print(sb);
    }
}
