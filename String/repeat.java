public class repeat {
    public static void main(String[] args){
        String str="abcdabcd";
     int r=helper(str);
     System.out.println(r);
    }
    public static int helper(String str){
        int c=1;
        int i=0;
        for(int j=0;j<str.length();j++){
            if(str.charAt(i)==str.charAt(j+1)){
                break;
            }
            else{
                c++;
            }
        }
        return c;
    }
    
}
