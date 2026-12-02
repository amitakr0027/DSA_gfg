class Solution {
    public int getSecondLargest(int[] arr) {
    //   int ans = 0;
    //   int max=0;
    //   for(int i =0;i<arr.length;i++){
    //       if(arr[i]>max){
    //           max=arr[i];
    //       }
    //   }
    //   ans= max;
    //   max=0;
    //     for(int i =0;i<arr.length;i++){
    //       if(arr[i]>=max && arr[i]!=ans){
    //           max=arr[i];
    //       }
    //   }
    //   if(max==ans) return -1;
    //   return max;
  
   Arrays.sort(arr);

          int n = arr.length;

          for (int i = n - 2; i >= 0; i--) {
              if (arr[i] != arr[n - 1]) {
                  return arr[i];
              }
          }

          return -1;
    }
}