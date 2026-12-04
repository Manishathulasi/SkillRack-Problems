import java.util.*;
public class Hello {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int odd=0, even=0;
        while(sc.hasNextInt()) {
            int n = sc.nextInt();
            int d = (n/10)%10;
            if(d%2==0)
                even = even+d;
            else
                odd = odd+d;
        }
        System.out.println(Math.max(odd,even));
    }
}
