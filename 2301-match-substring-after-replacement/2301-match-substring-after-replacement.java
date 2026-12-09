class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int k = sub.length();
        if (k > n) {
            return false;
        }

        // canReplace[oldChar][newChar] == true means oldChar can become newChar
        boolean[][] canReplace = new boolean[128][128];
        for (char[] pair : mappings) {
            canReplace[pair[0]][pair[1]] = true;
        }

        // Try every valid starting index i in s
        for (int i = 0; i <= n - k; i++) {
            boolean matches = true;

            for (int j = 0; j < k; j++) {
                char subChar = sub.charAt(j);
                char sChar = s.charAt(i + j);

                if (subChar != sChar && !canReplace[subChar][sChar]) {
                    matches = false;
                    break;
                }
            }

            if (matches) {
                return true;
            }
        }

        return false;
    }
}