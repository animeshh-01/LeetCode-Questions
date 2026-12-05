class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder(s.length());

        for (int i = 0; i < s.length(); i++) {
            char curr = s.charAt(i);
            if (sb.length() > 0) {
                char prev = sb.charAt(sb.length() - 1);
                int diff = Math.abs(prev - curr);
                if (diff == 1 || diff == 25) {
                    sb.deleteCharAt(sb.length() - 1);
                    continue;
                }
            }
            sb.append(curr);
        }

        return sb.toString();
    }
}