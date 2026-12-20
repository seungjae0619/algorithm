import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        String[] words = new String[n];
        for (int i = 0; i < n; i++) {
            words[i] = br.readLine();
        }

        Arrays.sort(words, Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder()));


        String[] distinctWords = Arrays.stream(words).distinct().toArray(String[]::new);


        StringBuilder sb = new StringBuilder();
        for (String word : distinctWords) {
            sb.append(word).append('\n');
        }
        System.out.print(sb);
    }

}
