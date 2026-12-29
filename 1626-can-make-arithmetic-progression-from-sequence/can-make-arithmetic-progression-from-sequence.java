class Solution {
    public boolean canMakeArithmeticProgression(int[] arr) {
        Arrays.sort(arr);
        int check=arr[1]-arr[0];
        int sub=0;
        
        for(int i=0; i<arr.length-1;i++){
           sub=arr[i+1]-arr[i];
           if(sub!=check){
            return false;
           }
        }
        return true;
        
    }
}