class Solution {
    public int binarySearch(int[] arr, int k) {
        // code here
        int index=-1;
        int low =0;
        int n=arr.length;
        int high=n-1;
        while(low<=high){
            int mid=(low+high)/2;
            if(arr[mid]==k){
                index=mid;
                high=mid-1;
            }
            else if(arr[mid]>k){
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return index;
    }
}