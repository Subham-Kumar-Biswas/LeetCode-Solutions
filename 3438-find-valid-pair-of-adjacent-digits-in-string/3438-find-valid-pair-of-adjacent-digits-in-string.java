class Solution {
    public String findValidPair(String s) {
        int[] frequency = new int[10];

        for (int i = 0; i < s.length(); i++) {
            int d = s.charAt(i) - '0';
            frequency[d]++;
        }

        for (int i = 0; i < s.length() - 1; i++) {
            int d1 = s.charAt(i) - '0';
            int d2 = s.charAt(i + 1) - '0';

            if (d1 != d2 && frequency[d1] == d1 && frequency[d2] == d2) {
                return s.substring(i, i+2);
            }
        }

        return "";
    }
}