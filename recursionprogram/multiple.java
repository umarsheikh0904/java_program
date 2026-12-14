public class multiple {
    public static void helper(int n,int k){
        if(k==0){
            return;
        }
        // recursive work
        helper(n,k-1);
        System.out.println(n*k);
    }
    public static void main(String[] args) {
        int n=12;
        int k=5;
        helper(n,k);
    }
}
