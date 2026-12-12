
import java.util.*;
public class Hello {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a[] = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        int pc = 0, nc = 0;
        int maxp = Integer.MIN_VALUE;
        int maxn = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            if (a[i] > 0) {
                pc++;
                if (a[i] > maxp) {
                    maxp = a[i];
                }
            } else if (a[i] < 0) {
                nc++;
                if (a[i] > maxn) {
                    maxn = a[i];
                }
            }
        }
        if (pc == 0 && nc == 0) {
            System.out.println("-1");
        } else if (pc >= nc && pc > 0) {
            System.out.println(maxp);
        } else {
            System.out.println(maxn);
        }
    }
}
