class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        
        int[] left = new int[n];
        left[0] = 1;
        left[1] = 2;
        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
        }

        int[] right = new int[n];
        right[n - 1] = 1;
        right[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
        }

        int ans = 0;
        for (int len : left) {
            ans = Math.max(ans, len);
        }

        for (int i = 0; i < n - 1; i++) {
            ans = Math.max(ans, left[i] + 1);
        }
        for (int i = 1; i < n; i++) {
            ans = Math.max(ans, 1 + right[i]);
        }

        for (int i = 1; i < n - 1; i++) {
            if (i + 2 < n) {
                int d2 = nums[i + 2] - nums[i + 1];
                if (nums[i + 1] - nums[i - 1] == 2 * d2) {
                    ans = Math.max(ans, 2 + right[i + 1]);
                }
            }
            if (i - 2 >= 0) {
                int d1 = nums[i - 1] - nums[i - 2];
                if (nums[i + 1] - nums[i - 1] == 2 * d1) {
                    ans = Math.max(ans, left[i - 1] + 2);
                }
            }
            if (i - 2 >= 0 && i + 2 < n) {
                int d1 = nums[i - 1] - nums[i - 2];
                int d2 = nums[i + 2] - nums[i + 1];
                if (d1 == d2 && nums[i + 1] - nums[i - 1] == 2 * d1) {
                    ans = Math.max(ans, left[i - 1] + 1 + right[i + 1]);
                }
            }
        }

        return ans;
    }
}