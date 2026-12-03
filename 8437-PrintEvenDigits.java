import java.util.*;
public class Hello{
  public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    long a[]=new long[n];
    long x=sc.nextLong();
    long y=sc.nextLong();
    for(int i=0;i<n;i++){
      a[i]=sc.longInt();
    }
    int sum=0;
    for(int i=0;i<n;i++){
      if(a[i]>=x && a[i]<=y){
        sum+=a[i];
      }
    }
    System.out.println(sum);
  }
}
      
