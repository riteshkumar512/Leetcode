class Solution {
    public int longestOnes(int[] nums, int k) {
        int n=nums.length;
        int maxCount=0;
        int zeroCount=0;
        int l=0,r=0;
        while(r<n){
            if  (nums[r]==0){
                zeroCount++;
            }
            if(zeroCount>k){
               
                if (nums[l]==0){
                    zeroCount--;
                }
                l++;
            }
            maxCount=r-l+1;
            r++;
        }
        return maxCount;
    }
}