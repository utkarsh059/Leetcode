class Solution {
    public int lengthOfLongestSubstring(String s) {
      int freq[]= new int[128];
        int low=0;
        int n=s.length();
        int maxLen=0;
        int currLen=0;
       for(int i=0; i<n; i++){
        char ch1=s.charAt(i);
        freq[ch1]++;
        while(freq[ch1]>1){
            char ch2=s.charAt(low);
            low++;
            freq[ch2]--;
        }
         currLen=i-low+1;
        maxLen=Math.max(maxLen,currLen);

       }
       return maxLen;
        
    }
}