import java.util.HashSet;
import java.util.Set;

class Solution {
    public int flipLights(int n, int presses) {
        Set<Integer> seen = new HashSet<>();
        int m = Math.min(n, 3);

        for (int mask = 0; mask < 16; mask++) {
            int b1 = (mask >> 0) & 1;
            int b2 = (mask >> 1) & 1;
            int b3 = (mask >> 2) & 1;
            int b4 = (mask >> 3) & 1;

            int total = b1 + b2 + b3 + b4;
            if (total <= presses && (presses - total) % 2 == 0) {
                int state = 0;
                if (m >= 1) state |= (b1 ^ b3 ^ b4) << 0;
                if (m >= 2) state |= (b1 ^ b2) << 1;
                if (m >= 3) state |= (b1 ^ b3) << 2;
                seen.add(state);
            }
        }

        return seen.size();
    }
}