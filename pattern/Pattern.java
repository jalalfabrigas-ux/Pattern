import java.util.Scanner;

public class Pattern {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size: ");
        int n = sc.nextInt();

        System.out.println("\n=== FULL PYRAMID ===");
        fullPyramid(n);

        System.out.println("\n=== RIGHT PYRAMID ===");
        rightPyramid(n);

        System.out.println("\n=== LEFT PYRAMID ===");
        leftPyramid(n);

        System.out.println("\n=== INVERTED PYRAMID ===");
        invertedPyramid(n);

        System.out.println("\n=== BOX ===");
        box(n);

        System.out.println("\n=== HOLLOW PYRAMID ===");
        hollowPyramid(n);

        System.out.println("\n=== HOLLOW BOX ===");
        hollowBox(n);

        System.out.println("\n=== DIAMOND ===");
        diamond(n);

        sc.close();
    }   static void fullPyramid(int n) {
        for (int i = 1; i <= n; i++) {
            for (int s = 1; s <= n - i; s++) System.out.print(" ");
            for (int j = 1; j <= 2 * i - 1; j++) System.out.print("*");
            System.out.println();
        }
    }   static void rightPyramid(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) System.out.print("*");
            System.out.println();
        }
    }   static void leftPyramid(int n) {
        for (int i = n; i >= 1; i--) {
            for (int s = 1; s < i; s++) System.out.print(" ");
            for (int j = 1; j <= n - i + 1; j++) System.out.print("*");
            System.out.println();
        }
    }   static void invertedPyramid(int n) {
        for (int i = n; i >= 1; i--) {
            for (int s = 1; s <= n - i; s++) System.out.print(" ");
            for (int j = 1; j <= 2 * i - 1; j++) System.out.print("*");
            System.out.println();
        }
    }   static void box(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) System.out.print("*");
            System.out.println();
        }
    }   static void hollowPyramid(int n) {
        for (int i = 1; i <= n; i++) {
            for (int s = 1; s <= n - i; s++) System.out.print(" ");
            if (i == 1 || i == n) {
                for (int j = 1; j <= 2 * i - 1; j++) System.out.print("*");
            } else {
                System.out.print("*");
                for (int s = 1; s <= 2 * (i - 1) - 1; s++) System.out.print(" ");
                System.out.print("*");
            }
            System.out.println();
        }
    }   static void hollowBox(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                if (i == 1 || i == n || j == 1 || j == n)
                    System.out.print("*");
                else
                    System.out.print(" ");
            }
            System.out.println();
        }
    }   static void diamond(int n) {
        for (int i = 1; i <= n; i++) {
            for (int s = 1; s <= n - i; s++) System.out.print(" ");
            for (int j = 1; j <= 2 * i - 1; j++) System.out.print("*");
            System.out.println();
        }
        for (int i = n - 1; i >= 1; i--) {
            for (int s = 1; s <= n - i; s++) System.out.print(" ");
            for (int j = 1; j <= 2 * i - 1; j++) System.out.print("*");
            System.out.println();
        }
    }
}