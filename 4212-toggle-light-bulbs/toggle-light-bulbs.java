class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        ArrayList<Integer> ans= new ArrayList<>();
        int n=bulbs.size();
        int count=1;
        for(int i=0;i<n; i++){
            count=0;
           for(int j=0; j<n; j++){
                 if(bulbs.get(i)==bulbs.get(j)){
                    count++;
                 }
           }
           if(count%2!=0&&!ans.contains(bulbs.get(i))){
             ans.add(bulbs.get(i));
           }
        }
        Collections.sort(ans);
        return ans;
        
    }
}