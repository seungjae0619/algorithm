import java.io.*;
import java.lang.reflect.Array;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
		int n = Integer.parseInt(br.readLine());
		for (int i = 0; i < n; i++) {
			String line = br.readLine();
			Stack<String> stack = new Stack<String>();

			for (char c : line.toCharArray()) {
				if (c == '(') {
					stack.push("(");
					continue;
				}
				if (c == ')') {
					if (stack.isEmpty()) {
						stack.push("ERROR");
						break;
					}
					stack.pop();
				}
			}
			if (stack.isEmpty()) {
				sb.append("YES").append("\n");
			}
			else sb.append("NO").append("\n");
		}
		System.out.print(sb);
    }

}
