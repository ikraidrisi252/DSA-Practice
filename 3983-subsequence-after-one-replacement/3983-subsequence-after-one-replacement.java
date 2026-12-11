
class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();

        int i0 = 0;
        int i1 = 0;

        for (int j = 0; j < t.length(); j++) {

            // Match using the pointer without replacement
            if (i1 < n && s.charAt(i1) == t.charAt(j)) {
                i1++;
            }

            // Allow one replacement
            i1 = Math.max(i1, i0 + 1);

            // Match without replacement
            if (i0 < n && s.charAt(i0) == t.charAt(j)) {
                i0++;
            }

            if (i1 >= n) {
                return true;
            }
        }

        return false;
    }
}
