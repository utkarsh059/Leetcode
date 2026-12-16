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