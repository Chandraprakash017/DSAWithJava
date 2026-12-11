class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) {
            return false;
        }

        // 1. Check if s is already a subsequence of t (0 replacements)
        if (isSubsequence(s, t)) {
            return true;
        }

        // prefixEnd[i]: earliest index in t after matching s[0..i-1]
        // -1 means s[0..i-1] cannot be matched in t
        int[] prefixEnd = new int[n];
        int tPtr = 0;
        for (int i = 0; i < n; i++) {
            prefixEnd[i] = tPtr;
            if (i < n && tPtr < m) {
                while (tPtr < m && t.charAt(tPtr) != s.charAt(i)) {
                    tPtr++;
                }
                if (tPtr < m) {
                    tPtr++; // consume matched char s[i]
                } else {
                    // Mark remaining prefixes unmatchable
                    for (int k = i + 1; k < n; k++) {
                        prefixEnd[k] = -1;
                    }
                    break;
                }
            }
        }

        // suffixStart[i]: latest index in t before matching s[i+1..n-1]
        // m means no suffix constraint (all of t is available)
        int[] suffixStart = new int[n];
        int rPtr = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            suffixStart[i] = rPtr;
            if (i > 0 && rPtr >= 0) {
                while (rPtr >= 0 && t.charAt(rPtr) != s.charAt(i)) {
                    rPtr--;
                }
                if (rPtr >= 0) {
                    rPtr--; // reserve matched char s[i] from right
                } else {
                    for (int k = i - 1; k >= 0; k--) {
                        suffixStart[k] = -2;
                    }
                    break;
                }
            }
        }

        // 2. Try replacing each index i in s with some character matching t[mid]
        for (int i = 0; i < n; i++) {
            int leftBound = prefixEnd[i];
            int rightBound = suffixStart[i];
            if (leftBound != -1 && rightBound != -2 && leftBound <= rightBound) {
                return true;
            }
        }

        return false;
    }

    private boolean isSubsequence(String s, String t) {
        int i = 0, j = 0;
        while (i < s.length() && j < t.length()) {
            if (s.charAt(i) == t.charAt(j)) {
                i++;
            }
            j++;
        }
        return i == s.length();
    }
}