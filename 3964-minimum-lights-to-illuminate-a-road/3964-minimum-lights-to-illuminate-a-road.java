class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // 1. Mark coverage of existing working bulbs using a difference array
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        // Build prefix sums to check which positions are already visible
        boolean[] lit = new boolean[n];
        int cur = 0;
        for (int i = 0; i < n; i++) {
            cur += diff[i];
            if (cur > 0) {
                lit[i] = true;
            }
        }

        // 2. Greedily place additional bulbs for unlit positions
        int added = 0;
        int i = 0;
        while (i < n) {
            if (lit[i]) {
                i++;
                continue;
            }
            // Place bulb at min(n - 1, i + 1), which covers up to min(n - 1, i + 2)
            added++;
            int bulbPos = Math.min(n - 1, i + 1);
            i = bulbPos + 2;
        }

        return added;
    }
}