public class BinarytoDecimal {
    public static int helper(String str){
        char[] arr=str.toCharArray();
        int dec=0;
        int base=1;
      int len=arr.length;
      for(int i=len-1;i>=0;i--){
        if(arr[i]=='1'){
            dec+=base;
        }
         base=base*2;
     }
        return dec;
    }

    public static void main(String[] args){
        String str="1101";
       System.out.println(helper(str));
    }
}
