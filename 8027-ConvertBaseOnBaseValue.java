import java.util.*;
public class Hello {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String n = sc.next();
        int x = sc.nextInt();
        int y = sc.nextInt();
        long num = 0;
        for(int i = 0; i < n.length(); i++) {
            num = num * x + (n.charAt(i) - '0');
        }
        String ans = "";
        while(num > 0) {
            ans = (num % y) + ans;
            num = num / y;
        }
        System.out.print(ans);
    }
}
