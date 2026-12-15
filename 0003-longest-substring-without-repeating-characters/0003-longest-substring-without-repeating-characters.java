class Solution {
    public int lengthOfLongestSubstring(String s) {
      int ans=0;
      int l=0;
      HashMap<Character,Integer>map=new HashMap<>();
      for(int r=0;r<s.length();r++){
        char ch=s.charAt(r);
        map.put(ch,map.getOrDefault(ch,0)+1);

        // if(map.get(ch)>1){
        //     ans=Math.max(ans,r-l);

            while(map.get(ch)>1){
                char leftChar=s.charAt(l);
                map.put(leftChar,map.get(leftChar)-1);
                l++;
            }
        // }
        ans=Math.max(ans,r-l+1);

        }
        return ans;
    }  
}