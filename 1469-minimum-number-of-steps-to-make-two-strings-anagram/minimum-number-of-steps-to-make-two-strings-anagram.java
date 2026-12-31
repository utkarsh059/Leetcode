class Solution {
    public int minSteps(String s, String t) {
        
        int freq1[]= new int[26];
        int freq2[]= new int[26];
        int ans=0;
        for(int i=0; i<t.length(); i++){
            char ch=t.charAt(i);
            freq1[ch-'a']++;
        }
        for(int i=0; i<s.length(); i++){
            char ch=s.charAt(i);
            freq2[ch-'a']++;
        }
        for(int i=0; i<s.length(); i++){
            char ch=s.charAt(i);
            if(freq1[ch-'a']<freq2[ch-'a']){
                int count=freq2[ch-'a']-freq1[ch-'a'];
                ans=ans+count;
                freq2[ch-'a']-=count;
            }

        }
        return ans;
        
    }
}