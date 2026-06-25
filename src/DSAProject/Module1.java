package DSAProject;
import java.util.*;

public class Module1 {

    // Restaurant class
    static class Restaurant {
        int id;
        String name;

        Restaurant(int id, String name) {
            this.id = id;
            this.name = name;
        }
    }

    // BST Node
    static class BSTNode {
        Restaurant data;
        BSTNode left, right;

        BSTNode(Restaurant data) {
            this.data = data;
        }
    }

    // BST for Restaurants
    static class RestaurantBST {
        BSTNode root;

        BSTNode insert(BSTNode node, Restaurant r) {
            if (node == null) return new BSTNode(r);

            if (r.id < node.data.id)
                node.left = insert(node.left, r);
            else if (r.id > node.data.id)
                node.right = insert(node.right, r);

            return node;
        }

        public void insertRestaurant(int id, String name) {
            root = insert(root, new Restaurant(id, name));
        }

        void inorder(BSTNode node) {
            if (node != null) {
                inorder(node.left);
                System.out.println("Restaurant ID: " + node.data.id + " Name: " + node.data.name);
                inorder(node.right);
            }
        }

        public void displayRestaurants() {
            if (root == null)
                System.out.println("No restaurants found.");
            else
                inorder(root);
        }
    }

    // AVL Tree Node
    static class AVLNode {
        int orderId, height;
        AVLNode left, right;

        AVLNode(int orderId) {
            this.orderId = orderId;
            height = 1;
        }
    }

    // AVL Tree for Orders
    static class AVLTree {
        AVLNode root;

        int height(AVLNode n) {
            return (n == null) ? 0 : n.height;
        }

        int getBalance(AVLNode n) {
            return (n == null) ? 0 : height(n.left) - height(n.right);
        }

        AVLNode rightRotate(AVLNode y) {
            AVLNode x = y.left;
            AVLNode T2 = x.right;

            x.right = y;
            y.left = T2;

            y.height = Math.max(height(y.left), height(y.right)) + 1;
            x.height = Math.max(height(x.left), height(x.right)) + 1;

            return x;
        }

        AVLNode leftRotate(AVLNode x) {
            AVLNode y = x.right;
            AVLNode T2 = y.left;

            y.left = x;
            x.right = T2;

            x.height = Math.max(height(x.left), height(x.right)) + 1;
            y.height = Math.max(height(y.left), height(y.right)) + 1;

            return y;
        }

        AVLNode insert(AVLNode node, int orderId) {
            if (node == null) return new AVLNode(orderId);

            if (orderId < node.orderId)
                node.left = insert(node.left, orderId);
            else if (orderId > node.orderId)
                node.right = insert(node.right, orderId);
            else
                return node;

            node.height = 1 + Math.max(height(node.left), height(node.right));
            int balance = getBalance(node);

            if (balance > 1 && orderId < node.left.orderId)
                return rightRotate(node);

            if (balance < -1 && orderId > node.right.orderId)
                return leftRotate(node);

            if (balance > 1 && orderId > node.left.orderId) {
                node.left = leftRotate(node.left);
                return rightRotate(node);
            }

            if (balance < -1 && orderId < node.right.orderId) {
                node.right = rightRotate(node.right);
                return leftRotate(node);
            }

            return node;
        }

        public void insertOrder(int orderId) {
            root = insert(root, orderId);
        }

        void inorder(AVLNode node) {
            if (node != null) {
                inorder(node.left);
                System.out.print(node.orderId + " ");
                inorder(node.right);
            }
        }

        public void displayOrders() {
            if (root == null)
                System.out.println("No orders found.");
            else {
                inorder(root);
                System.out.println();
            }
        }
    }
}
