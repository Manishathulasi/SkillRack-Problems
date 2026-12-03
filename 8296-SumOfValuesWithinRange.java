import java.util.*;
public class Hello {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long a[] = new long[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextLong();
        }
        int count = 0;
        for (int i = 0; i < n; i++) {
            long temp = a[i];
            int flag = 1;
            while (temp > 0) {
                long d = temp % 10;

                if (d % 2 != 0) {
                    flag = 0;
                    break;
                }
                temp = temp / 10;
            }
            if (flag == 1) {
                System.out.print(a[i] + " ");
                count++;
            }
        }
        if (count == 0) {
            System.out.println("-1");
        }
    }
}
