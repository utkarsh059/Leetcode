class Solution {
    public boolean Vowel(char ch){
          return ch=='a'|| ch=='e'||ch=='i'||ch=='o'||ch=='u';
                     
    }
    public int maxVowels(String s, int k) {
        int count=0;
        int max=0;

        for(int i=0; i<k; i++){
            char ch=s.charAt(i);
            if(Vowel(ch)){
                count++;
            }
        }
          max=  Math.max(count,max);
          for(int i=k; i<s.length(); i++){
           char ch=s.charAt(i);
            //remove
            if(Vowel(s.charAt(i-k))){
                count--;
            }
            //add
            if(Vowel(ch)){
                count++;
            }
            //update
             max=  Math.max(count,max);
          }
          return max;   
    }
}