class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        int n = arr.length;
        int l = 0 , h = n-1;
        int var = -1;
        while (l<=h){
         int m = (l+h)/2;
         if (arr[m]>arr[m+1] ){
            if (arr[m]>arr[m-1]){
            var = m;
            break;
            }
            h = m-1;
         }
         else if (arr[m]<arr[m+1]){
            l = m+1;
            
         }
          
        
    }
    return var;
    }
}
