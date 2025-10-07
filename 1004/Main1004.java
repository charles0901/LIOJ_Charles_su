import java.math.BigInteger;
import java.util.Scanner;

public class Main1004 {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int M = Integer.parseInt(sc.nextLine()); // 讀取比賽組數
        for (int i = 0; i < M; i++) {
            String line = sc.nextLine();
            String[] parts = line.split("\\s+"); // 根據空白分隔輸入

            BigInteger A = new BigInteger(parts[0]);
            BigInteger B = new BigInteger(parts[1]);
            int K = Integer.parseInt(parts[2]);

            int comparison = A.compareTo(B); // 比較 A 和 B

            String result;
            if (comparison == 0) {
                result = "DRAW";
            } else if ((comparison > 0 && K == 1) || (comparison < 0 && K == -1)) {
                result = "A";
            } else {
                result = "B";
            }

            System.out.println(result);
        }

        sc.close();
    }
}