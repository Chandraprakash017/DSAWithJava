import java.util.*;

class Solution {
    private String s1, s2;
    private int n1, n2;
    private Boolean[][][] memo;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.n1 = s1.length();
        this.n2 = s2.length();
        // diff ranges from -999 to 999 (at most 3 consecutive digits); offset by 1000
        this.memo = new Boolean[n1 + 1][n2 + 1][2001];
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == n1 && j == n2) {
            return diff == 0;
        }
        int offset = diff + 1000;
        if (memo[i][j][offset] != null) {
            return memo[i][j][offset];
        }

        boolean ans = false;

        if (diff == 0) {
            if (i < n1 && j < n2 && Character.isLetter(s1.charAt(i)) && Character.isLetter(s2.charAt(j))) {
                ans = s1.charAt(i) == s2.charAt(j) && dfs(i + 1, j + 1, 0);
            } else {
                if (i < n1 && Character.isDigit(s1.charAt(i))) {
                    for (int[] parse : digitParses(s1, i)) {
                        if (dfs(parse[0], j, parse[1])) {
                            ans = true;
                            break;
                        }
                    }
                }
                if (!ans && j < n2 && Character.isDigit(s2.charAt(j))) {
                    for (int[] parse : digitParses(s2, j)) {
                        if (dfs(i, parse[0], -parse[1])) {
                            ans = true;
                            break;
                        }
                    }
                }
            }
        } else if (diff > 0) {
            if (j < n2) {
                if (Character.isLetter(s2.charAt(j))) {
                    ans = dfs(i, j + 1, diff - 1);
                } else {
                    for (int[] parse : digitParses(s2, j)) {
                        if (dfs(i, parse[0], diff - parse[1])) {
                            ans = true;
                            break;
                        }
                    }
                }
            }
        } else { // diff < 0
            if (i < n1) {
                if (Character.isLetter(s1.charAt(i))) {
                    ans = dfs(i + 1, j, diff + 1);
                } else {
                    for (int[] parse : digitParses(s1, i)) {
                        if (dfs(parse[0], j, diff + parse[1])) {
                            ans = true;
                            break;
                        }
                    }
                }
            }
        }

        return memo[i][j][offset] = ans;
    }

    // Returns list of [nextIndex, sumOfParsedNumbers] for the digit run starting at start
    private List<int[]> digitParses(String s, int start) {
        List<int[]> res = new ArrayList<>();
        int end = start;
        while (end < s.length() && Character.isDigit(s.charAt(end))) {
            end++;
        }
        backtrack(s, start, end, 0, res);
        return res;
    }

    private void backtrack(String s, int idx, int end, int sum, List<int[]> res) {
        if (idx == end) {
            res.add(new int[]{end, sum});
            return;
        }
        int val = 0;
        for (int k = idx; k < end; k++) {
            val = val * 10 + (s.charAt(k) - '0');
            backtrack(s, k + 1, end, sum + val, res);
        }
    }
}