class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int ans=0;
        int n= nums.length;
        int i=0;
        int count=0;
        while(i<n){
            if(nums[i]==1){
                count ++;
                ans=Math.max(count,ans);
            }
            else{
                count=0;
            }
            i++;
        }
        return ans;
    }
}