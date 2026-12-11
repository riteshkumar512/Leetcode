class Solution {
    public int subarraysWithKDistinct(int[] nums, int k) {
        return atMost(nums,k)-atMost(nums,k-1);
    }
    public static int atMost(int[]nums,int k){
        int n=nums.length;
        int i=0;
        int ans=0;

        HashMap<Integer,Integer> map = new HashMap<>();

        for(int r=0;r<n;r++){
            map.put(nums[r],map.getOrDefault(nums[r],0)+1);
        
            while(map.size()>k){
                map.put(nums[i],map.get(nums[i])-1);
                if(map.get(nums[i])==0){
                    map.remove(nums[i]);
                }                
                i++;
            }
            ans+=r-i+1;
            
        }
        return ans;
    }
}