class Solution {
    public int reverseDegree(String s) {
        int revDeg = 0;

        for (int i = 0; i < s.length(); i++) {
            int revRank = 'z' - s.charAt(i) + 1;
            revDeg += (i + 1) * revRank;
        }

        return revDeg;
    }
}