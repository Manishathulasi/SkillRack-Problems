import java.util.*;
public class Hello{
  public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int k=sc.nextInt();
    for(int i=n-k;i<n;i++){
      System.out.print(i+" ");
    }
  }
}
