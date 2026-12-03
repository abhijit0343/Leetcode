class Solution {
    public int mySqrt(int x) {
        if (x < 2) return x;

        int low = 1, high = x / 2;
        int ans = 0;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            // use long to avoid overflow: mid*mid can exceed 2^31 - 1
            if ((long) mid * mid <= x) {
                ans = mid;       // mid is a valid candidate, try bigger
                low = mid + 1;
            } else {
                high = mid - 1;  // too big, go smaller
            }
        }
        return ans;
    }
}