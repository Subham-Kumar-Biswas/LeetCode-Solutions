class Solution {
    public boolean isBalanced(String num) {
        int diff = 0;

        for (int i = 0; i < num.length(); i++) {
            int d = num.charAt(i) - '0';

            diff += (i % 2 == 0) ? d : -d;
        }

        return diff == 0;
    }

    /*public boolean isBalanced(String num) {
        int odd = 0;
        int even = 0;

        for (int i = 0; i < num.length(); i++) {
            int d = num.charAt(i) - '0';
            if (i % 2 == 0) {
                even += d;
            } else {
                odd += d;
            }
        }

        return odd == even;
    }*/

    /*public boolean isBalanced(String num) {
        int odd = 0;
        int even = 0;

        for (int i = 0; i < num.length(); i+=2) {
            int d = num.charAt(i) - '0';
            even += d;
        }

        for (int i = 1; i < num.length(); i+=2) {
            int d = num.charAt(i) - '0';
            odd += d;
        }

        return even == odd;
    }*/
}