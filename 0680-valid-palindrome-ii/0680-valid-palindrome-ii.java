class Solution {
    public boolean validPalindrome(String s) {
        int l=0;
        int r=s.length()-1;
        int count=0;
        while(l<=r){
            if(s.charAt(l)==s.charAt(r)){
                l++;
                r--;
            }
           else {
            return isPalindrome(s,l+1,r)|| isPalindrome(s,l,r-1);
           }
        }
        return true;
    }

    public boolean isPalindrome(String s,int low,int high){
        while(low<high){
            if (s.charAt(low)!=s.charAt(high)){
            return false;
        }
            low++;
            high--;
        }
        
        return true;
    }
}