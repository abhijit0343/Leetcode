class Solution {
    public int beautySum(String s) {
        int n = s.length();
        int sum = 0;

        for (int i = 0; i < n; i++) {
            int[] freq = new int[26]; // reset for each starting index

            for (int j = i; j < n; j++) {
                freq[s.charAt(j) - 'a']++; // extend substring s[i..j]

                int max = 0, min = Integer.MAX_VALUE;
                for (int f : freq) {
                    if (f > 0) { // ignore absent characters
                        max = Math.max(max, f);
                        min = Math.min(min, f);
                    }
                }
                sum += max - min;
            }
        }
        return sum;
    }
}