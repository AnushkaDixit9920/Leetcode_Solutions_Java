class Solution {
    private byte[][][] memo;
    private int n1, n2;

    public boolean possiblyEquals(String s1, String s2) {
        n1 = s1.length();
        n2 = s2.length();
        // diff is in [-999, 999], shifted by +1000 -> [1, 1999]
        memo = new byte[n1 + 1][n2 + 1][2000];
        return dfs(s1, s2, 0, 0, 0);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff) {
        byte cached = memo[i][j][diff + 1000];
        if (cached != 0) {
            return cached == 2;
        }

        boolean ans = false;

        if (diff == 0) {
            if (i == n1 && j == n2) {
                ans = true;
            } else if (i == n1 || j == n2) {
                ans = false;
            } else if (Character.isDigit(s1.charAt(i))) {
                int num = 0;
                for (int k = i; k < Math.min(n1, i + 3) && Character.isDigit(s1.charAt(k)); k++) {
                    num = num * 10 + (s1.charAt(k) - '0');
                    if (dfs(s1, s2, k + 1, j, num)) {
                        ans = true;
                        break;
                    }
                }
            } else if (Character.isDigit(s2.charAt(j))) {
                int num = 0;
                for (int k = j; k < Math.min(n2, j + 3) && Character.isDigit(s2.charAt(k)); k++) {
                    num = num * 10 + (s2.charAt(k) - '0');
                    if (dfs(s1, s2, i, k + 1, -num)) {
                        ans = true;
                        break;
                    }
                }
            } else {
                ans = (s1.charAt(i) == s2.charAt(j)) && dfs(s1, s2, i + 1, j + 1, 0);
            }
        } else if (diff > 0) {
            if (j < n2) {
                if (Character.isDigit(s2.charAt(j))) {
                    int num = 0;
                    for (int k = j; k < Math.min(n2, j + 3) && Character.isDigit(s2.charAt(k)); k++) {
                        num = num * 10 + (s2.charAt(k) - '0');
                        if (dfs(s1, s2, i, k + 1, diff - num)) {
                            ans = true;
                            break;
                        }
                    }
                } else {
                    ans = dfs(s1, s2, i, j + 1, diff - 1);
                }
            }
        } else { // diff < 0
            if (i < n1) {
                if (Character.isDigit(s1.charAt(i))) {
                    int num = 0;
                    for (int k = i; k < Math.min(n1, i + 3) && Character.isDigit(s1.charAt(k)); k++) {
                        num = num * 10 + (s1.charAt(k) - '0');
                        if (dfs(s1, s2, k + 1, j, diff + num)) {
                            ans = true;
                            break;
                        }
                    }
                } else {
                    ans = dfs(s1, s2, i + 1, j, diff + 1);
                }
            }
        }

        memo[i][j][diff + 1000] = (byte) (ans ? 2 : 1);
        return ans;
    }
}