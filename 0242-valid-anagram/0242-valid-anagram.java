class Solution {
    public boolean isAnagram(String s, String t) {
     int n=s.length();
     int k=t.length();   

    int[] sCount=new int[26];
    for(char c:s.toCharArray()){
        sCount[c-'a']++;
    }
     int[] tCount=new int[26];
    for(char c:t.toCharArray()){
        tCount[c-'a']++;
    }

    if(Arrays.equals(sCount,tCount)){
        return true;
    }
    return false;
    }
}