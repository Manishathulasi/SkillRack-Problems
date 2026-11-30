import java.util.*;
public class Hello {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int x = sc.nextInt();
        String a[] = new String[n];
        int count = 0;
        for(int i = 0; i < n; i++) {
            a[i] = sc.next();
            if(a[i].length() != x) {
                System.out.println(a[i]);
                count++;
            }
        }
        if(count == 0) {
            System.out.println(-1);
        }
    }
}
