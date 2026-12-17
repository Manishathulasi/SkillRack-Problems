import java.util.*;
public class Hello {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String n = sc.next();
        System.out.println("(" + n.substring(0,3) + ") " +
                           n.substring(3,6) + " " +
                           n.substring(6,9));
    }
}
