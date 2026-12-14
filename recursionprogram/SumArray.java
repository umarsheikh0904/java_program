public class SumArray {
    static int helper(int[] arr,int idx){
        if(arr[idx]==arr.length){
           return arr[idx];
        }
        int smallans=helper(arr,idx+1);
        int ans=arr[idx]+smallans;
        return ans;
    }
    public static void main(String[] args) {
      int[] arr={1,2,3,4,5};  
      System.out.println(helper(arr,0));
    }
}
