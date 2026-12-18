import java.util.*;
public class Hello{
  public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    String s=sc.nextLine();
    int n=s.length();
    int p=1,sum=0;
    for(int i=0;i<n/2;i++){
      p=p*(s.charAt(i)-'0');
    }
    for(int i=n/2;i<n;i++){
      sum=sum+(s.charAt(i)-'0');
    }
    System.out.println(p+sum);
  }
}
    
