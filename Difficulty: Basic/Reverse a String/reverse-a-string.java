class Solution {
    public static String reverseString(String s) {
        // code here
        String p ="";
        for(int i=s.length()-1;i>=0;i--){
            p=p+s.charAt(i);
        }
        return p;
    }
}