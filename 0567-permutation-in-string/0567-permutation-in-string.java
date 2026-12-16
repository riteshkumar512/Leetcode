class Solution {
    public boolean checkInclusion(String s1, String s2) {
    int n=s2.length();
    int k=s1.length();
    int l=0;

    int[] s1Count=new int[26];
    int[] s2Count=new int[26];


    for(char c:s1.toCharArray()){
        s1Count[c-'a']++;
    }


    for(int i=0;i<n;i++){

        char c=s2.charAt(i);        
        s2Count[c-'a']++;


        if(i-l+1>k){
            char lch=s2.charAt(l);
            s2Count[lch-'a']--;
            l++;
        }
        if(i-l+1 == k && Arrays.equals(s1Count,s2Count)){
            return true;
        
        }
    }
    return false;
    }
}