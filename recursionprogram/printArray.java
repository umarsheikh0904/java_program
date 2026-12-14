public class printArray {
    static void helper(int[] arr,int idx){
        if(idx==arr.length){
            return;
        }
        System.out.print(arr[idx]+" ");
        helper(arr,idx+1);
    }
   public static void main(String[] args) {
    int[] arr={5,6,4,8,3};
    helper(arr,0);
   }
}
