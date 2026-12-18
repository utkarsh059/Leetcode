class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int n= nums.length;
        int low=0;
        int high=0;
        int sum=0;
        int minlen=Integer.MAX_VALUE;
        while(high<nums.length){
            sum+=nums[high];
            high++;
            while(sum>=target){
                int currentWindow=high-low;
              minlen=Math.min(minlen,currentWindow);
                sum=sum-nums[low];
                low++;
            }
        }

        if(minlen == Integer.MAX_VALUE) {
            return 0;
        }
        return minlen;

        }
}