import java.util.Scanner;

public class SubSet {
 static void subset(int[] a,int n,int idx,int sum){
    if(idx>=a.length){
        System.out.println(sum);
        return;
    }
    subset(a,n,idx+1,sum+a[idx]);
    subset(a,n,idx+1,sum);
 } 
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int[] a=new int[n];
    for(int i=0;i<n;i++){
        a[i]=sc.nextInt();
    }
    subset(a,n,0,0);
   }  
}
