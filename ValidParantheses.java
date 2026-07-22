public class ValidParantheses {
     public static int longestValidParantheses(String str){
        int maxLen = 0;
        int left = 0;
        int right = 0;
        // left to right
        for(int i =0;i<str.length();i++){
            if(str.charAt(i)=='('){
                left++;
            }else{
                right++;
            }
            if(left==right){
                maxLen = Math.max(maxLen , 2*right);
            }else if(right>left){
                left = right = 0;
            }  
        }
        left = right = 0;
        // right to left 
        for(int i = str.length()-1 ; i>0; i--){
            if(str.charAt(i)=='('){
                left++;
            }else{
                right++;
            }
            if(left == right){
                maxLen = Math.max(maxLen , 2*left);
            }else if(left>right){
                left = right = 0;
            }
        }
        return maxLen;
    }
    public static void main(String[] args){
        String str = "(()";
        String str2 = ")()())";
        System.out.println("length = " + longestValidParantheses(str));
        System.out.println("length = " + longestValidParantheses(str2));
    }
}
