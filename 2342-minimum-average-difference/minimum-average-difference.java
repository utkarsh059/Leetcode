class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n= nums.length;
        long totalSum=0;
        long ans=0;
        long min=Integer.MAX_VALUE;
        long sum1=0;
        long avg1=0;
        long avg2=0;
        long sum2=0;
        int k=0;
        int minIndex=0;
        for(int i=0;i<n; i++){
          totalSum=totalSum+nums[i];
        }
        for(int i=0; i<n; i++){
            k++;
            sum1=sum1+nums[i];
            sum2=totalSum-sum1;
            avg1=sum1/k;
            if(i==n-1){
                avg2=0;
            }
            else{ 
            avg2=sum2/(n-k);
            }
            ans=Math.abs(avg1-avg2);
            if(ans<min){
                min=ans;
                minIndex=i;
            }
           
        }
        return minIndex;
    
    }
}