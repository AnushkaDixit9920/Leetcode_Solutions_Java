

class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        
        if (n > m) {
            return false;
        }
        
        if (n == 1) {
            return true;
        }
        
        int[] L = new int[n];
        Arrays.fill(L, Integer.MAX_VALUE);
        int tIdx = 0;
        for (int i = 0; i < n; i++) {
            while (tIdx < m && t.charAt(tIdx) != s.charAt(i)) {
                tIdx++;
            }
            if (tIdx < m) {
                L[i] = tIdx;
                tIdx++;
            } else {
                break;
            }
        }
        
        if (L[n - 1] != Integer.MAX_VALUE) {
            return true;
        }
        
        int[] R = new int[n];
        Arrays.fill(R, -1);
        tIdx = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (tIdx >= 0 && t.charAt(tIdx) != s.charAt(i)) {
                tIdx--;
            }
            if (tIdx >= 0) {
                R[i] = tIdx;
                tIdx--;
            } else {
                break;
            }
        }
        
        for (int i = 0; i < n; i++) {
            if (i == 0) {
                if (R[1] >= 1) {
                    return true;
                }
            } else if (i == n - 1) {
                if (L[n - 2] != Integer.MAX_VALUE && L[n - 2] <= m - 2) {
                    return true;
                }
            } else {
                if (L[i - 1] != Integer.MAX_VALUE && R[i + 1] != -1 && L[i - 1] + 1 < R[i + 1]) {
                    return true;
                }
            }
        }
        
        return false;
    }
}