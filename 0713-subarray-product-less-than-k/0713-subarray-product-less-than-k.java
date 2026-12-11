class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
     int n=nums.length;
     int l=0;
     int ans=0;
     int p=1;

     for(int r=0;r<n;r++){
        p=p*nums[r];

        while(p >= k && l<=r){
            p=p/nums[l];
            l++;
        }
         ans+=(r-l+1);

     }   
    return ans;
    }
}