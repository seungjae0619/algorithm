import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine().trim());

        int count = 0;
        int answer = -1;

        for (int i = n; i >= 0; i -= 3) {
            if (i % 5 == 0) {
                answer = count + i / 5;
                break;
            }
            count++;
        }
        System.out.println(answer);
    }
}
