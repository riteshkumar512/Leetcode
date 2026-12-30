class Solution {
    public boolean isPalindrome(int x) {
        if(x<0){
            return false;
        }
        int rev = rverseANumber (x,0);
        if(rev==x){
            return true;
        }
        return false;
    }
    public static int rverseANumber(int n,int ans){
        int digit=n%10;
        ans=ans*10+digit;
        if (n/10==0){
            return ans ;
        }
        return rverseANumber(n/10,ans);
    }


}