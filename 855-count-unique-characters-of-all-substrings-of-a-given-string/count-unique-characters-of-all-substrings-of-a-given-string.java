import java.util.Arrays;

class Solution {
    public int uniqueLetterString(String s) {
        int n = s.length();
        int[] last1 = new int[26]; 
        int[] last2 = new int[26]; 
        Arrays.fill(last1, -1);
        Arrays.fill(last2, -1);

        int total = 0;

        for (int i = 0; i < n; i++) {
            int idx = s.charAt(i) - 'A';
            total += (last1[idx] - last2[idx]) * (i - last1[idx]);
            last2[idx] = last1[idx];
            last1[idx] = i;
        }

        for (int c = 0; c < 26; c++) {
            total += (last1[c] - last2[c]) * (n - last1[c]);
        }

        return total;
    }
}