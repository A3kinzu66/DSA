class Solution {
    public int search(int[] nums, int target) {
         int n = nums.length;
        
            int l = 0;
            int h = n-1;
            boolean found = false;
            while(l<=h){
                int m = (l+h)/2;
                if (nums[m]<target){
                    l = m+1;
                }
                else if (nums[m]>target){
                    h = m-1;
                }
                else if (nums[m]==target){
                    found = true;
                    return m;
                }
            }
            return -1;
            } 
    }
