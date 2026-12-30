import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

		int a = Integer.parseInt(br.readLine());
		int b = Integer.parseInt(br.readLine());
		int c = Integer.parseInt(br.readLine());

		int[] arr = new int[10];
		for (char n : String.valueOf(a * b * c).toCharArray()) {
			arr[n - '0']++;
		}

		for (int n : arr) {
			sb.append(n).append("\n");
		}
		System.out.print(sb.toString());
    }
}
