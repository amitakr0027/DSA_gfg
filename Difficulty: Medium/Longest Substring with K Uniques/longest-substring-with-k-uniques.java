class Solution {
  public int longestKSubstr(String s, int k) {
    // code here
    int result = -1;
    int[] freq = new int[26];
    int i = 0;
    int j = 0;
    int count = 0;


    while (j < s.length()) {

      freq[s.charAt(j) - 'a']++;
      if (freq[s.charAt(j) - 'a'] == 1) {
        count++;
      }
       if(count==k) {
          result=Math.max(result,j-i+1);
      }
      j++;
      
      
      while(count>k){
          freq[s.charAt(i)-'a']--;
          if(freq[s.charAt(i)-'a']==0) count--;
          i++;
      }
     
    }
    return result;
  }
}