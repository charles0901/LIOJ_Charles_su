import java.util.*;

public class Main1007 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int M = Integer.parseInt(sc.nextLine());

        List<String> names = new ArrayList<>();
        List<Integer> scores = new ArrayList<>();

        int maxScore = -1;

        for (int i = 0; i < M; i++) {
            String line = sc.nextLine();
            String[] parts = line.split(" ");
            String name = parts[0];
            int score = Integer.parseInt(parts[1]);

            names.add(name);
            scores.add(score);

            if (score > maxScore) {
                maxScore = score;
            }
        }

        for (int i = 0; i < M; i++) {
            if (scores.get(i) == maxScore) {
                System.out.println(names.get(i));
            }
        }

    }
}