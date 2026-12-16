class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> st= new ArrayDeque<>();
        int n=tokens.length;
        for(int i=0; i<n; i++){
           if(!tokens[i].equals("+") &&
              !tokens[i].equals("-") &&
            !tokens[i].equals("*") &&
            !tokens[i].equals("/")) {

            int num=Integer.parseInt(tokens[i]);
            st.push(num);
            }
            if(tokens[i].equals("+") &&!st.isEmpty()){
              int a= st.pop();
              int b=st.pop();
              int sum=a+b;
              st.push(sum);
            }
            if(tokens[i].equals("-") &&!st.isEmpty()){
              int b= st.pop();
              int a=st.pop();
              int sub=a-b;
              st.push(sub);
            }
                if(tokens[i].equals("*") &&!st.isEmpty()){
              int a= st.pop();
              int b=st.pop();
              int mul=a*b;
              st.push(mul);
            }
                if(tokens[i].equals("/") &&!st.isEmpty()){
              int b= st.pop();
              int a=st.pop();
              int div=a/b;
              st.push(div);
            }
        }
        return st.peek();
        
    }
}