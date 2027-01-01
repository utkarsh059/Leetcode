/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int s=1; 
        int e=n;
        while(s<=e){
            int mid=s+(e-s)/2;
            boolean bad= isBadVersion(mid);
    
            if(bad==false){
                s=mid+1;
            }
            if(bad==true){
                e=mid-1;
            }
        }
   
        return s;
        
    }
}