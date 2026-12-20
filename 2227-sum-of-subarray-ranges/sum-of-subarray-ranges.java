import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long res = 0;
        Deque<Integer> stack = new ArrayDeque<>();

        // 1. Add sum of subarray maximums
        for (int i = 0; i <= n; i++) {
            while (!stack.isEmpty() && (i == n || nums[stack.peek()] <= nums[i])) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                res += (long) nums[mid] * (mid - left) * (i - mid);
            }
            stack.push(i);
        }

        stack.clear();

        // 2. Subtract sum of subarray minimums
        for (int i = 0; i <= n; i++) {
            while (!stack.isEmpty() && (i == n || nums[stack.peek()] >= nums[i])) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                res -= (long) nums[mid] * (mid - left) * (i - mid);
            }
            stack.push(i);
        }

        return res;
    }
}