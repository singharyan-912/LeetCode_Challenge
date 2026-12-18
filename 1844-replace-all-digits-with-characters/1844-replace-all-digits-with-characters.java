class Solution {
    public String replaceDigits(String s) {
        int n = s.length();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < n; i++) {
            char curr = s.charAt(i);

            if (Character.isDigit(curr)) {
                char prev = s.charAt(i - 1);
                int sa = curr - '0';
                char newChar = (char) (prev + sa);
                sb.append(newChar);
            } else {
                sb.append(curr);
            }
        }

        return sb.toString();
    }
}
