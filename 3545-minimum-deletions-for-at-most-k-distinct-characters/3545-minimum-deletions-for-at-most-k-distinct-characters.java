import java.util.Arrays;

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        int[] counts = new int[26];
        int distinct = 0;
        for (int f : freq) {
            if (f > 0) {
                counts[distinct++] = f;
            }
        }

        if (distinct <= k) {
            return 0;
        }

        Arrays.sort(counts, 0, distinct);

        int deletions = 0;
        int toRemove = distinct - k;
        for (int i = 0; i < toRemove; i++) {
            deletions += counts[i];
        }

        return deletions;
    }
}