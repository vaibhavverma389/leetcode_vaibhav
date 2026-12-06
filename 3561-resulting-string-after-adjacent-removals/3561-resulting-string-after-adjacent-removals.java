class Solution {
    public String resultingString(String s) {
        StringBuilder stack = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);
            int size = stack.length();

            if (size > 0) {
                char previous = stack.charAt(size - 1);
                int difference = Math.abs(current - previous);

                if (difference == 1 || difference == 25) {
                    stack.setLength(size - 1);
                    continue;
                }
            }

            stack.append(current);
        }

        return stack.toString();
    }
}