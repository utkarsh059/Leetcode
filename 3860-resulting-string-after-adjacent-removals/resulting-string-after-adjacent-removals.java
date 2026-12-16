class Solution {
    public String resultingString(String s) {
        int n=s.length();
        Deque<Character> st= new ArrayDeque<>();
        StringBuilder ans = new StringBuilder();
        for(int i=0; i<n; i++){
            char ch=s.charAt(i);
          if(!st.isEmpty()&& (Math.abs(st.peek()-ch)==1 ||(st.peek() == 'a' && ch == 'z') || (st.peek() == 'z' && ch == 'a'))){
            st.pop();
          }
          else{
          st.push(ch);
        }
        }
        while(!st.isEmpty()){
            ans.append(st.pop());
        }
        return ans.reverse().toString();
    }
}