class Solution {
    public int findTheWinner(int n, int k) {
        Deque<Integer> q= new ArrayDeque<>();
        for(int i=1; i<=n; i++){
            q.offer(i);
        }
        while(q.size()!=1 && !q.isEmpty()){
            int i=0;
           while(i<k-1){
            int value=q.pollFirst();
            q.offerLast(value);
            i++;
        }
        q.pollFirst();
        }
        return q.peek();
        
    }
}