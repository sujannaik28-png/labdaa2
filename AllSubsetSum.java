 import java.util.Scanner;

public class AllSubsetSum {

    static int[] arr;
    static int n, target;
    static boolean found = false;

    static void subset(int index, int sum, String s) {

        // If target found
        if (sum == target) {
            found = true;
            System.out.println(s);
            return;   // IMPORTANT
        }

        // Stop condition
        if (index == n || sum > target) {
            return;
        }

        // Include current element
        subset(index + 1,
               sum + arr[index],
               s + arr[index] + " ");

        // Exclude current element
        subset(index + 1,
               sum,
               s);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        n = sc.nextInt();

        arr = new int[n];

        System.out.println("Enter elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter target sum: ");
        target = sc.nextInt();

        System.out.println("\nAll Possible Subsets are:");

        subset(0, 0, "");

        if (!found) {
            System.out.println("No subset found");
        }

        sc.close();
    }
} 
    

