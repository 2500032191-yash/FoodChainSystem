package DSAProject;
import java.util.*;

public class Module2 {

    // B-Tree using TreeMap
    static class MenuBTree {
        TreeMap<Integer, String> menu = new TreeMap<>();

        public void addItem(int foodId, String foodName) {
            menu.put(foodId, foodName);
        }

        public void displayMenu() {
            if (menu.isEmpty()) {
                System.out.println("Menu is empty.");
                return;
            }

            for (Map.Entry<Integer, String> e : menu.entrySet()) {
                System.out.println("Food ID: " + e.getKey() + " Food Name: " + e.getValue());
            }
        }
    }

    // B+ Tree using TreeMap
    static class BPlusTree {
        TreeMap<Integer, String> priceMap = new TreeMap<>();

        public void addFood(int price, String foodName) {
            priceMap.put(price, foodName);
        }

        public void rangeQuery(int minPrice, int maxPrice) {
            SortedMap<Integer, String> result = priceMap.subMap(minPrice, true, maxPrice, true);

            if (result.isEmpty()) {
                System.out.println("No food items in this range.");
                return;
            }

            for (Map.Entry<Integer, String> e : result.entrySet()) {
                System.out.println("Price: " + e.getKey() + " Food: " + e.getValue());
            }
        }
    }

    // Segment Tree
    static class SegmentTree {
        int[] tree;
        int n;

        public SegmentTree(int[] arr) {
            n = arr.length;
            tree = new int[4 * n];
            build(arr, 0, n - 1, 1);
        }

        void build(int[] arr, int start, int end, int node) {
            if (start == end) {
                tree[node] = arr[start];
                return;
            }

            int mid = (start + end) / 2;
            build(arr, start, mid, 2 * node);
            build(arr, mid + 1, end, 2 * node + 1);
            tree[node] = tree[2 * node] + tree[2 * node + 1];
        }

        int query(int node, int start, int end, int l, int r) {
            if (r < start || l > end) return 0;
            if (l <= start && end <= r) return tree[node];

            int mid = (start + end) / 2;
            return query(2 * node, start, mid, l, r) +
                   query(2 * node + 1, mid + 1, end, l, r);
        }

        public int rangeQuery(int l, int r) {
            return query(1, 0, n - 1, l, r);
        }
    }

    // Fenwick Tree
    static class FenwickTree {
        int[] bit;
        int n;

        public FenwickTree(int n) {
            this.n = n;
            bit = new int[n + 1];
        }

        public void update(int index, int value) {
            while (index <= n) {
                bit[index] += value;
                index += index & (-index);
            }
        }

        public int query(int index) {
            int sum = 0;
            while (index > 0) {
                sum += bit[index];
                index -= index & (-index);
            }
            return sum;
        }
    }
}