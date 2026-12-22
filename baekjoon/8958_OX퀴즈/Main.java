import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

		int n = Integer.parseInt(br.readLine());

		for (int i = 0; i < n; i++) {
			char[] ch = br.readLine().toCharArray();
			int total = 0;
			int count = 0;
			for (char c : ch) {
				if (c == 'O') {
					count++;
					total += count;
				}
				else count = 0;
			}
			sb.append(total).append("\n");
 		}
		System.out.print(sb);
    }
}
