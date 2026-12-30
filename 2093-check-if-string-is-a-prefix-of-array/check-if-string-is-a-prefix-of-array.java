class Solution {
    public boolean isPrefixString(String s, String[] words) {
      StringBuilder check= new StringBuilder();
         for(int i=0; i<words.length; i++){
            check.append(words[i]);
            if(check.length()==s.length()){
                break;
            }
         }
         return check.toString().equals(s);
        
    }
}