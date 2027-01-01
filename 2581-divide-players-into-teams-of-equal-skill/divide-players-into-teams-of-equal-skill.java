class Solution {
    public long dividePlayers(int[] skill) {
        int n=skill.length;
        Arrays.sort(skill);
        int s=0;
        int e=n-1;
        long sum=0;
        long total=0;
        long mul=1;
          for(int i=0; i<n; i++){
             total+=skill[i];
          }
          long first=total/(n/2);
         while(s<e){
      if(skill[s]+skill[e]==first){
         mul=skill[s]*skill[e];
         sum=sum+mul;
         s++;
         e--;
      }
      else{
        return -1;
      }
     }
     return sum;
        
    }
}