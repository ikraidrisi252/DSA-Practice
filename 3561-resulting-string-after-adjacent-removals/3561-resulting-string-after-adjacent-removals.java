class Solution {
    public String resultingString(String s) {
        StringBuilder stack = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char curr = s.charAt(i);
            if (stack.length() > 0) {
                char prev = stack.charAt(stack.length() - 1);
                int diff = Math.abs(curr - prev);
                if (diff == 1 || diff == 25) {
                    stack.deleteCharAt(stack.length() - 1);
                    continue;
                }
            }
            stack.append(curr);
        }

        return stack.toString();
    }
}