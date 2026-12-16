class Solution {
    public long maxProduct(int[] nums) {
        int a=0;
        int b=0;
        long ans=0;
        Arrays.sort(nums);
        int n=nums.length;
        int index=0;
        for(int i=0; i<n; i++){
            if(Math.abs(nums[i])>Math.abs(a)){
                a=nums[i];
                index=i;
            }
        }
        for(int i=0; i<n; i++){
            if(i==index){
                continue;
            }
            if(Math.abs(nums[i])>Math.abs(b)){
                b=nums[i];
            }
        }
         ans=Math.abs((long)a*b)*100000L;
        return ans;
        
    }
}