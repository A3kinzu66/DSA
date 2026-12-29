class Solution {
    public long mySqrt(long x) {

        if (x == 0) return 0;

        long lo = 1;
        long hi = x;
        long var = 0;

        while (lo <= hi) {
            long mid = lo + (hi - lo) / 2;

            if (mid == x / mid) return mid;

            else if (mid < x / mid) {
                lo = mid + 1;
                var = mid;
            }
            else {
                hi = mid - 1;
            }
        }

        return var;
    }

    public int arrangeCoins(int n) {
        long j = mySqrt(8L * n + 1);
        long k = (j - 1) / 2;
        return (int) k;
    }
}