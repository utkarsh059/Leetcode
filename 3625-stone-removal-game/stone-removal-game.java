class Solution {
    public boolean canAliceWin(int n) {
        if(n<10){
            return false;
        }
        if(n>=10&&n<19){
            return true;
        }
        if(n>=27&&n<34){
            return true;
        }
        if(n>=40&&n<45){
            return true;
        }
        if(n>=49){
            return true;
        }
        return false;
        
    }
}