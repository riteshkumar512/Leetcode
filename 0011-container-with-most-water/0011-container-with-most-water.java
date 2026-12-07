class Solution {
    public int maxArea(int[] height) {
        int n=height.length;
        int low=0;
        int high=n-1;
        int ans=0;

        while(low<high){
            int maxwater=(high-low)* Math.min(height[low],height[high]);
            ans=Math.max(maxwater,ans);
            if(height[low]>=height[high]){
                high--;
            }else{
                low++;
            }
        }
        return ans;
    }
}