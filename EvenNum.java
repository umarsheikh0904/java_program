public class EvenNum{
public static void helper(int n){
    if(n==0){
        return;
    }
    helper(n-1);
     if(n%2==0){
   ystem.out.println(n);
    }
    

}
public static void main(String[] args){
    int n=17;
    helper(n);
}
}