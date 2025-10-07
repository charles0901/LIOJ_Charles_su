import java.util.Scanner;

public class Main1003 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 讀取字串數量
        int n = Integer.parseInt(scanner.nextLine());
        StringBuilder combined = new StringBuilder();

        // 拼接所有字串
        for (int i = 0; i < n; i++) {
            combined.append(scanner.nextLine());
        }

        String S = combined.toString();

        // 讀取索引數量
        int m = Integer.parseInt(scanner.nextLine());
        StringBuilder result = new StringBuilder();

        // 讀取每個索引並取出對應字元（注意：從 1 開始）
        for (int i = 0; i < m; i++) {
            int index = Integer.parseInt(scanner.nextLine());
            result.append(S.charAt(index - 1));
        }

        // 輸出結果
        System.out.println(result.toString());

        scanner.close();
    }
}
