class Solution {
    public String makeGood(String s) {
        Deque<Character> st= new ArrayDeque<>();
        for(int i=0; i<s.length(); i++){
            char ch=s.charAt(i);
     
            if (!st.isEmpty() && Character.toLowerCase(ch) == Character.toLowerCase(st.peek()) && ch!=st.peek()){
                st.pop();
            }
            else{
                st.push(ch);
            }
        }
        StringBuilder ans= new StringBuilder();
        while(!st.isEmpty()){
            ans.append(st.peek());
            st.pop();
        }
        return ans.reverse().toString();
        
    }
}