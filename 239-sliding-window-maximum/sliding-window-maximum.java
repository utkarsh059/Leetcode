class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> dq= new ArrayDeque<>();
        int n=nums.length;
        int ans[]= new int[n-k+1];
        int ansIndex=0;
//step 1 Process first k size window
        for(int i=0; i<k; i++){
            int element=nums[i];
            while(!dq.isEmpty()&& nums[dq.peekLast()]<element){
                dq.pollLast();
            }
            dq.offerLast(i);
        }

        ans[ansIndex]= nums[dq.peekFirst()];
        ansIndex++;
        //Now for next remaining window ,remove,add,find ans
        for(int i=k; i<n; i++){
            while(!dq.isEmpty()&& dq.peekFirst()<=i-k){
                dq.pollFirst();
        }
         while(!dq.isEmpty()&& nums[dq.peekLast()]<nums[i]){
                dq.pollLast();
      }
           
        dq.offerLast(i);

        ans[ansIndex]= nums[dq.peekFirst()];
        ansIndex++;
        }
        return ans;
        
    }
}