import java.util.*;

public class Main1006
{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt(); // 座位總數（偶數）
        int M = sc.nextInt(); // 被佔用的座位數
        Set<Integer> occupied = new HashSet<>();

        for (int i = 0; i < M; i++) {
            occupied.add(sc.nextInt());
        }

        int count = 0;

        // 橫向相鄰：奇偶成對 (1,2), (3,4), ...
        for (int i = 1; i < N; i += 2) {
            if (!occupied.contains(i) && !occupied.contains(i + 1)) {
                count++;
            }
        }

        // 縱向相鄰：左排 (1,3), (3,5), ..., 右排 (2,4), (4,6), ...
        for (int i = 1; i <= N - 2; i += 2) { // 左排
            if (!occupied.contains(i) && !occupied.contains(i + 2)) {
                count++;
            }
        }
        for (int i = 2; i <= N - 2; i += 2) { // 右排
            if (!occupied.contains(i) && !occupied.contains(i + 2)) {
                count++;
            }
        }

        System.out.println(count);
    }
}
