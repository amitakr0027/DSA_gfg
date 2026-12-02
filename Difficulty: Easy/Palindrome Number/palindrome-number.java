class Solution {
    public boolean isPalindrome(int n) {
        int org=n;
        if(n<0){
            n=n*-1;
        }
        org=n;
        if(n<10) return true;
        int rev=0;
        while(n>0){
            int digit = n%10;
             rev=rev*10+digit;
            n/=10;
        }
        return rev==org;
        
    }
}