class Solution {
    public int[] searchRange(int[] nums, int target) {
        int []arr= new int [2];
        int n = nums.length;
        int var = -1;
        int sas = -1;
        
            int l1 = 0, l2 = 0;
            int h1 = n-1 ,h2 = n-1;
            
            while(l1<=h1 || l2 <=h2){
                 if (l1 <= h1) {
                int m = l1 + (h1 - l1) / 2;

                if (nums[m] == target) {
                    var = m;
                    h1 = m - 1;
                } 
                else if (nums[m] < target) {
                    l1 = m + 1;
                } 
                else {
                    h1 = m - 1;
                }
            }

            // Last occurrence
            if (l2 <= h2) {
                int m2 = l2 + (h2 - l2) / 2;

                if (nums[m2] == target) {
                    sas = m2;
                    l2 = m2 + 1;
                } 
                else if (nums[m2] < target) {
                    l2 = m2 + 1;
                } 
                else {
                    h2 = m2 - 1;
                }
            }
            }
            arr[0]=var;
            arr[1]=sas;
            

            return arr;
    
}
}