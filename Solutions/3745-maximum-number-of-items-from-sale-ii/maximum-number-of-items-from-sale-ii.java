import java.util.Arrays;
import java.util.Comparator;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int maxFactor = 0;
        long minPrice = Long.MAX_VALUE;

        for (int[] item : items) {
            if (item[0] > maxFactor) {
                maxFactor = item[0];
            }
            if (item[1] < minPrice) {
                minPrice = item[1];
            }
        }

        int[] freq = new int[maxFactor + 1];
        for (int[] item : items) {
            freq[item[0]]++;
        }

        // gainByFactor[f] = count of items j (j != i) with factor[j] divisible by f
        int[] gainByFactor = new int[maxFactor + 1];
        for (int f = 1; f <= maxFactor; f++) {
            if (freq[f] == 0) continue;
            int multiples = freq[f] - 1;
            for (int mult = 2 * f; mult <= maxFactor; mult += f) {
                multiples += freq[mult];
            }
            gainByFactor[f] = multiples;
        }

        // Collect [price, gain] only when buying a boosted copy beats buying minPrice copies
        long[][] pairs = new long[n][2];
        int count = 0;
        for (int[] item : items) {
            long price = item[1];
            long gain = gainByFactor[item[0]];
            if (gain > 0 && price < 2 * minPrice) {
                pairs[count][0] = price;
                pairs[count][1] = gain;
                count++;
            }
        }

        Arrays.sort(pairs, 0, count, Comparator.comparingLong(a -> a[0]));

        long remBudget = budget;
        long totalItems = 0;

        for (int i = 0; i < count; i++) {
            long price = pairs[i][0];
            long gain = pairs[i][1];
            if (remBudget < price) {
                continue;
            }
            long take = Math.min(gain, remBudget / price);
            totalItems += 2 * take;
            remBudget -= take * price;
            if (take < gain) {
                break;
            }
        }

        totalItems += remBudget / minPrice;

        return (int) totalItems;
    }
}