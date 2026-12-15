
import java.util.*;
public class Hello {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        ArrayList<String> a = new ArrayList<>();
        String num = "";
        for(int i=0; i<s.length(); i++) {
            char ch = s.charAt(i);
            if(ch >= '0' && ch <= '9') {
                num = num + ch;
            }
            else {
                if(num.length() > 0) {
                    a.add(num);
                    num = "";
                }
            }
        }
        if(num.length() > 0) {
            a.add(num);
        }
        int n = a.size();
        if(n % 2 == 1) {
            System.out.println(a.get(n/2));
        }
        else {
            System.out.println(a.get(n/2-1)+" "+a.get(n/2));
        }
    }
}
