class Solution {
    int single(int[] arr) {
        // code here
        int xor=0;
        for(int ele:arr){
            xor ^= ele;
        }
        return xor;
    }
}