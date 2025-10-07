import java.util.Scanner;

public class Main1002 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            int a = scanner.nextInt();
            int b = scanner.nextInt();

            if (a == 0 && b == 0) {
                break; // 結束輸入
            }
            if( (a-b)>0 ) {
                System.out.println("a, b->"+a);
            }

            if( (a-b)<0 ) {
                System.out.println("a, b->"+b);
            }

            if( (a-b)==0 ) {
                System.out.println("a, b->"+a);
            }

        }

        scanner.close();
    }
}