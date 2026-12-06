class Solution {
	public int binarySearch(int[] arr, int k) {
		int left=0;
		int right=arr.length;
		
		while(left<=right){
		    int mid = left+(right-left)/2;
		    if(arr[mid]<k){
		        left=mid+1;
		    } else if( arr[mid]>k){
		        right=mid-1;
		        
		    } else {
		        return mid;
		    }
		}
		return -1;
	}
}
