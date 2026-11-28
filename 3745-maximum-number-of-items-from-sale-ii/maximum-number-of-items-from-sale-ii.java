import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int[] cnt = new int[n + 1];
        long minPrice = Long.MAX_VALUE;

        for (int[] item : items) {
            cnt[item[0]]++;
            minPrice = Math.min(minPrice, item[1]);
        }

        int[] mult = new int[n + 1];
        for (int f = 1; f <= n; f++) {
            if (cnt[f] > 0) {
                for (int m = f; m <= n; m += f) {
                    mult[f] += cnt[m];
                }
            }
        }

        List<int[]> bundles = new ArrayList<>();
        long limit = 2L * minPrice;
        for (int[] item : items) {
            int m = mult[item[0]] - 1;
            int price = item[1];
            if (m > 0 && price < limit) {
                bundles.add(new int[]{price, m});
            }
        }

        bundles.sort((a, b) -> Integer.compare(a[0], b[0]));

        long ans = 0;
        long rem = budget;
        for (int[] b : bundles) {
            long price = b[0];
            long count = b[1];
            if (rem < price) {
                break;
            }
            long take = Math.min(count, rem / price);
            ans += 2 * take;
            rem -= take * price;
        }

        ans += rem / minPrice;
        return (int) ans;
    }
}