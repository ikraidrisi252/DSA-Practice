class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) return n;

        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = 1;
        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) left[i] = left[i - 1] + 1;
            else left[i] = 1;
        }

        right[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) right[i] = right[i + 1] + 1;
            else right[i] = 1;
        }

        int ans = 0;
        for (int x : left) ans = Math.max(ans, x); // no replacement

        for (int i = 0; i < n; i++) {
            int a = (i - 1 < 0) ? 0 : left[i - 1];
            int b = (i + 1 >= n) ? 0 : right[i + 1];

            if (i - 1 >= 0 && i + 1 < n && nums[i - 1] > nums[i + 1]) {
                // dono side nahi judenge, sirf ek side + i
                ans = Math.max(ans, Math.max(a, b) + 1);
            } else {
                // dono jud jayenge ya ek side hi hai
                ans = Math.max(ans, a + b + 1);
            }
        }

        return Math.min(ans, n);
    }
}