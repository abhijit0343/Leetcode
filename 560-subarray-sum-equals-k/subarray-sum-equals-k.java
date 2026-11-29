import java.util.HashMap;

class Solution {
    public int subarraySum(int[] nums, int k) {

        var map = new HashMap<Integer, Integer>();

        map.put(0, 1);

        int sum = 0;
        int count = 0;

        for (int num : nums) {
            sum += num;

            int remaining = sum - k;

            count += map.getOrDefault(remaining, 0);

            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }

        return count;
    }
}