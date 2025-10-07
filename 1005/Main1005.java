import java.util.*;

public class Main1005 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        List<Integer> inputs = new ArrayList<>();

        while (sc.hasNextLine()) {
            String line = sc.nextLine().trim();
            if (line.isEmpty()) continue;
            int num = Integer.parseInt(line);
            if (num == 0) break;
            inputs.add(num);
        }

        for (int n : inputs) {
            int pair = sumOfProperDivisors(n);
            if (pair != n && sumOfProperDivisors(pair) == n) {
                System.out.println(pair);
            } else {
                System.out.println("QQ");
            }
        }
    }

    // 計算真因數和（不包含自己）
    public static int sumOfProperDivisors(int n) {
        int sum = 1;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                sum += i;
                int other = n / i;
                if (other != i) sum += other;
            }
        }
        return sum;
    }
}