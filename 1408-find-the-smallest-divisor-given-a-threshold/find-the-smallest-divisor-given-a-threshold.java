class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        int low = 1;
        int high = 0;
        for (int n : nums) high = Math.max(high, n);

        int ans = high;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (sumOfDivisions(nums, mid) <= threshold) {
                ans = mid;        // valid, try a smaller divisor
                high = mid - 1;
            } else {
                low = mid + 1;    // sum too large, need a bigger divisor
            }
        }
        return ans;
    }

    private int sumOfDivisions(int[] nums, int divisor) {
        int sum = 0;
        for (int n : nums) {
            sum += (n + divisor - 1) / divisor;  // ceil(n / divisor)
        }
        return sum;
    }
}