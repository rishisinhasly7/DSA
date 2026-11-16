class Solution {
    public String longestPalindrome(String s) {
        if (s == null || s.length() < 1) return "";
        
        int n = s.length();
        boolean[][] dp = new boolean[n][n];
        int start = 0;
        int maxLen = 1;

        for (int i = 0; i < n; i++) {
            dp[i][i] = true;
        }

        for (int i = 1; i < n; i++) {
            int k = i;
            for (int j = 0; j < n && k < n; j++) {
                int len = k - j + 1;
                
                if (s.charAt(j) == s.charAt(k)) {
                    if (len == 2 || dp[j + 1][k - 1]) {
                        dp[j][k] = true;
                        if (len > maxLen) {
                            start = j;
                            maxLen = len;
                        }
                    }
                }
                k++;
            }
        }
        
        return s.substring(start, start + maxLen);
    }
}