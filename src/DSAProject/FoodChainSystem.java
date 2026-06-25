package DSAProject;
import java.util.*;

public class FoodChainSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Module1.RestaurantBST bst = new Module1.RestaurantBST();
        Module1.AVLTree avl = new Module1.AVLTree();
        Module2.MenuBTree menu = new Module2.MenuBTree();

        Module3.Graph g3 = new Module3.Graph(5);
        g3.addEdge(0, 1, 4);
        g3.addEdge(0, 2, 2);
        g3.addEdge(1, 2, 1);
        g3.addEdge(1, 3, 5);
        g3.addEdge(2, 4, 7);

        Module4.Graph g4 = new Module4.Graph(5);
        g4.addEdge(0, 1, 4);
        g4.addEdge(0, 2, 2);
        g4.addEdge(1, 2, 1);
        g4.addEdge(1, 3, 5);
        g4.addEdge(2, 4, 7);

        int choice;

        do {
            System.out.println("\n========== FOODCHAIN SYSTEM ==========");
            System.out.println("1. Add Restaurant (BST)");
            System.out.println("2. Display Restaurants");
            System.out.println("3. Add Order (AVL)");
            System.out.println("4. Display Orders");

            System.out.println("5. Add Menu Item (B-Tree)");
            System.out.println("6. Display Menu");
            System.out.println("7. B+ Tree Range Query");
            System.out.println("8. Segment Tree Query");
            System.out.println("9. Fenwick Tree Query");

            System.out.println("10. BFS");
            System.out.println("11. DFS");
            System.out.println("12. Minimum Spanning Tree");

            System.out.println("13. Dijkstra");
            System.out.println("14. Bellman Ford");
            System.out.println("15. Floyd Warshall");
            System.out.println("16. Topological Sort");

            System.out.println("17. Merge Sort");
            System.out.println("18. Quick Sort");
            System.out.println("19. Heap Sort");
            System.out.println("20. Counting Sort");
            System.out.println("21. Radix Sort");

            System.out.println("22. Activity Selection");
            System.out.println("23. Fractional Knapsack");
            System.out.println("24. 0/1 Knapsack");
            System.out.println("25. Longest Increasing Subsequence");

            System.out.println("0. Exit");
            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                // MODULE 1
                case 1:
                    System.out.print("Enter Restaurant ID: ");
                    int rid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Restaurant Name: ");
                    String rname = sc.nextLine();
                    bst.insertRestaurant(rid, rname);
                    System.out.println("Restaurant added.");
                    break;

                case 2:
                    bst.displayRestaurants();
                    break;

                case 3:
                    System.out.print("Enter Order ID: ");
                    int oid = sc.nextInt();
                    avl.insertOrder(oid);
                    System.out.println("Order added.");
                    break;  

                case 4:
                    avl.displayOrders();
                    break;

                // MODULE 2
                case 5:
                    System.out.print("Enter Food ID: ");
                    int fid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Food Name: ");
                    String fname = sc.nextLine();
                    menu.addItem(fid, fname);
                    System.out.println("Menu item added.");
                    break;

                case 6:
                    menu.displayMenu();
                    break;

                case 7:
                    Module2.BPlusTree bpt = new Module2.BPlusTree();
                    bpt.addFood(100, "Burger");
                    bpt.addFood(150, "Sandwich");
                    bpt.addFood(250, "Pizza");
                    bpt.addFood(300, "Biryani");
                    bpt.rangeQuery(100, 250);
                    break;

                case 8:
                    int[] orders = {10, 20, 30, 40, 50};
                    Module2.SegmentTree st = new Module2.SegmentTree(orders);
                    System.out.println("Range Sum (1 to 3) = " + st.rangeQuery(1, 3));
                    break;

                case 9:
                    Module2.FenwickTree ft = new Module2.FenwickTree(5);
                    ft.update(1, 10);
                    ft.update(2, 20);
                    ft.update(3, 30);
                    System.out.println("Prefix Sum till 3 = " + ft.query(3));
                    break;

                // MODULE 3
                case 10:
                    g3.bfs(0);
                    break;

                case 11:
                    g3.dfs(0);
                    break;

                case 12:
                    g3.primMST();
                    break;

                // MODULE 4
                case 13:
                    g4.dijkstra(0);
                    break;

                case 14:
                    g4.bellmanFord(0);
                    break;

                case 15:
                    g4.floydWarshall();
                    break;

                case 16:
                    Module4.TopologicalGraph tg = new Module4.TopologicalGraph(6);
                    tg.addEdge(5, 2);
                    tg.addEdge(5, 0);
                    tg.addEdge(4, 0);
                    tg.addEdge(4, 1);
                    tg.addEdge(2, 3);
                    tg.addEdge(3, 1);
                    tg.topologicalSort();
                    break;

                // MODULE 5
                case 17:
                    int[] arr1 = {45, 12, 89, 33, 7};
                    Module5.MergeSort ms = new Module5.MergeSort();
                    ms.sort(arr1, 0, arr1.length - 1);
                    Module5.printArray(arr1);
                    break;

                case 18:
                    int[] arr2 = {55, 23, 9, 81, 14};
                    Module5.QuickSort qs = new Module5.QuickSort();
                    qs.sort(arr2, 0, arr2.length - 1);
                    Module5.printArray(arr2);
                    break;

                case 19:
                    int[] arr3 = {12, 11, 13, 5, 6, 7};
                    Module5.HeapSort hs = new Module5.HeapSort();
                    hs.sort(arr3);
                    Module5.printArray(arr3);
                    break;

                case 20:
                    int[] arr4 = {4, 2, 2, 8, 3, 3, 1};
                    Module5.CountingSort cs = new Module5.CountingSort();
                    cs.sort(arr4);
                    Module5.printArray(arr4);
                    break;

                case 21:
                    int[] arr5 = {170, 45, 75, 90, 802, 24, 2, 66};
                    Module5.RadixSort rs = new Module5.RadixSort();
                    rs.sort(arr5);
                    Module5.printArray(arr5);
                    break;

                // MODULE 6
                case 22:
                    int[] start = {1, 3, 0, 5, 8, 5};
                    int[] finish = {2, 4, 6, 7, 9, 9};
                    Module6.ActivitySelection as = new Module6.ActivitySelection();
                    as.selectActivities(start, finish);
                    break;

                case 23:
                    int[] weights = {10, 20, 30};
                    int[] profits = {60, 100, 120};
                    Module6.FractionalKnapsack fk = new Module6.FractionalKnapsack();
                    fk.solve(weights, profits, 50);
                    break;

                case 24:
                    int[] wt = {10, 20, 30};
                    int[] val = {60, 100, 120};
                    Module6.ZeroOneKnapsack zok = new Module6.ZeroOneKnapsack();
                    System.out.println("Maximum Profit = " + zok.solve(wt, val, 50, wt.length));
                    break;

                case 25:
                    int[] growth = {10, 22, 9, 33, 21, 50, 41, 60};
                    Module6.LIS lis = new Module6.LIS();
                    System.out.println("Length of LIS = " + lis.findLIS(growth));
                    break;

                case 0:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 0);

        sc.close();
    }
}