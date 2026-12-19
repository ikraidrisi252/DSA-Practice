class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder prefix = new StringBuilder();
        int targetLen = s.length();

        for (String word : words) {
            prefix.append(word);

            if (prefix.length() > targetLen) {
                return false;
            }
            if (prefix.length() == targetLen) {
                return prefix.toString().equals(s);
            }
        }

        return false;
    }
}