package DSAProject;
import java.util.*;

public class Module6 {

    // Activity Selection
    static class ActivitySelection {
        public void selectActivities(int[] start, int[] finish) {
            int n = start.length;

            System.out.println("Selected Activities:");
            int i = 0;
            System.out.println("(" + start[i] + ", " + finish[i] + ")");

            for (int j = 1; j < n; j++) {
                if (start[j] >= finish[i]) {
                    System.out.println("(" + start[j] + ", " + finish[j] + ")");
                    i = j;
                }
            }
        }
    }

    // Fractional Knapsack
    static class FractionalKnapsack {
        static class Item {
            int weight, profit;

            Item(int weight, int profit) {
                this.weight = weight;
                this.profit = profit;
            }
        }

        public void solve(int[] weights, int[] profits, int capacity) {
            int n = weights.length;
            Item[] items = new Item[n];

            for (int i = 0; i < n; i++)
                items[i] = new Item(weights[i], profits[i]);

            Arrays.sort(items, (a, b) ->
                Double.compare((double) b.profit / b.weight, (double) a.profit / a.weight));

            double totalProfit = 0;

            for (Item item : items) {
                if (capacity >= item.weight) {
                    capacity -= item.weight;
                    totalProfit += item.profit;
                } else {
                    totalProfit += ((double) item.profit / item.weight) * capacity;
                    break;
                }
            }

            System.out.println("Maximum Profit = " + totalProfit);
        }
    }

    // 0/1 Knapsack
    static class ZeroOneKnapsack {
        public int solve(int[] wt, int[] val, int W, int n) {
            int[][] dp = new int[n + 1][W + 1];

            for (int i = 0; i <= n; i++) {
                for (int w = 0; w <= W; w++) {
                    if (i == 0 || w == 0)
                        dp[i][w] = 0;
                    else if (wt[i - 1] <= w)
                        dp[i][w] = Math.max(val[i - 1] + dp[i - 1][w - wt[i - 1]], dp[i - 1][w]);
                    else
                        dp[i][w] = dp[i - 1][w];
                }
            }
            return dp[n][W];
        }
    }

    // LIS
    static class LIS {
        public int findLIS(int[] arr) {
            int n = arr.length;
            int[] dp = new int[n];
            Arrays.fill(dp, 1);

            int max = 1;

            for (int i = 1; i < n; i++) {
                for (int j = 0; j < i; j++) {
                    if (arr[i] > arr[j] && dp[i] < dp[j] + 1)
                        dp[i] = dp[j] + 1;
                }
                if (dp[i] > max)
                    max = dp[i];
            }

            return max;
        }
    }
}