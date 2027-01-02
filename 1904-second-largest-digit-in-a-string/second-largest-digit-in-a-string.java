class Solution {
    public int secondHighest(String s) {
        int fir = -1;
        int sec = -1;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= '0' && c <= '9') {
                int digit = c - '0';
                if (digit > fir) {
                    sec = fir;
                    fir = digit;
                } else if (digit > sec && digit < fir) {
                    sec = digit;
                }
            }
        }

        return sec;
    }
}