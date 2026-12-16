class Solution {
    public int maxDistinct(String s) {
        HashSet<Character> ans = new HashSet<>();
        for(int i=0; i<s.length(); i++){
            char ch= s.charAt(i);
            ans.add(ch);
        }
        return ans.size();
        
    }
}

// class Solution {
//     public int maxDistinct(String s) {
//         int n=s.length();
//         int[]freq = new int[26];

//         for (int i=0; i<n; i++) {
//             freq[s.charAt(i)-'a']++;
//         }

//         int repeated=0;

//         for (int i=0; i<26; i++) {
//             if (freq[i]>1) {
//                 repeated +=freq[i]-1;
//             }
//         }
//         return n-repeated;
//     }
// }