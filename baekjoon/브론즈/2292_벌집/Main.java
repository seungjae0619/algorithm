import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		int n = Integer.parseInt(br.readLine());
		int rooms = 1;
		int x = 0;
		while (rooms < n) {
			x++;
			rooms += 6 * x;
		}
		System.out.println(x+1);
    }
}
