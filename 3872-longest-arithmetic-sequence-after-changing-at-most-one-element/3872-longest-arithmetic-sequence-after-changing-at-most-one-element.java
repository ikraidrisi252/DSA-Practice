class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        int[] left = new int[n];
        left[0] = 1;
        left[1] = 2;
        int ans = 2;

        for (int i = 2; i < n; i++) {
            if ((long) nums[i] - nums[i - 1] == (long) nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
            ans = Math.max(ans, Math.min(n, left[i] + 1));
        }

        int[] right = new int[n];
        right[n - 1] = 1;
        right[n - 2] = 2;
        ans = Math.max(ans, Math.min(n, right[n - 2] + 1));

        for (int i = n - 3; i >= 0; i--) {
            if ((long) nums[i + 1] - nums[i] == (long) nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
            ans = Math.max(ans, Math.min(n, right[i] + 1));
        }

        for (int i = 1; i < n - 1; i++) {
            long diff = (long) nums[i + 1] - nums[i - 1];
            if (diff % 2 == 0) {
                long d = diff / 2;

                int lLen = 1;
                if (i >= 2 && (long) nums[i - 1] - nums[i - 2] == d) {
                    lLen = left[i - 1];
                }

                int rLen = 1;
                if (i + 2 < n && (long) nums[i + 2] - nums[i + 1] == d) {
                    rLen = right[i + 1];
                }

                ans = Math.max(ans, lLen + 1 + rLen);
            }
        }

        return ans;
    }
}