class Solution {
    public int singleNonDuplicate(int[] nums) {
       int n = nums.length;
       int lo = 1 ; 
       int hi = n-2;
       if (n == 1) return nums[0];
       if (nums[0]!= nums[1]) return nums[0];
       if (nums[n-1]!= nums[n-2]) return nums[n-1];
       while (lo <= hi) {
        int mid = lo + (hi-lo)/2;
        if (nums[mid]!= nums[mid+1]&& nums[mid]!= nums[mid-1] ) return nums[mid];
        int f = mid; 
        int s = mid;
        if (nums[mid]!= nums[mid+1]&& nums[mid]== nums[mid-1]){
            f = mid-1;
        }
        else {
            s = mid+1;
        }
            int lc = (s + f ) / 2;
            if (lc%2 == 0){
                lo = mid+1;
            }
            else hi = mid-1;
        
       
    }
return 0;
    }
}