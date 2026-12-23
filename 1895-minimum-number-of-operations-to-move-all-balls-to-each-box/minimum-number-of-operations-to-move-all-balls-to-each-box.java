class Solution {
    public int[] minOperations(String boxes) {
        int n= boxes.length();
        int ans[]= new int[n];
        int k=0;
        for(int i=0; i<n; i++){
            char ch1= boxes.charAt(i);
            int check=ch1-'0';
            int sum=0;
            for(int j=n-1; j>=0; j--){
               char ch2=boxes.charAt(j);
                int check2=ch2-'0';
                if(check2==1 &&j!=i){
                    int sub=Math.abs(j-i);
                    sum+=sub;
                }
            }
                ans[k]=sum;
                k++;
            }
            return ans;
           
        }    
}