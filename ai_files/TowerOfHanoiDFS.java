import java.util.Scanner;

public class TowerOfHanoiDFS {

    public static void dfsHanoi(int n, char fromRod, char toRod, char auxRod) {
        // Base case: only one disk to move
        if (n == 1) {
            System.out.println("Move disk 1 from " + fromRod + " to " + toRod);
            return;
        }

        // Step 1: Move top n-1 disks from source to auxiliary (DFS left branch)
        dfsHanoi(n - 1, fromRod, auxRod, toRod);

        // Step 2: Move the nth (largest) disk from source to destination
        System.out.println("Move disk " + n + " from " + fromRod + " to " + toRod);

        // Step 3: Move n-1 disks from auxiliary to destination (DFS right branch)
        dfsHanoi(n - 1, auxRod, toRod, fromRod);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of disks: ");
        if (!sc.hasNextInt()) {
            System.out.println("Invalid input. Please enter a positive integer.");
            sc.close();
            return;
        }

        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Number of disks must be greater than zero.");
            sc.close();
            return;
        }

        System.out.println("\nSequence of moves:");
        dfsHanoi(n, 'A', 'C', 'B'); // A = source, C = destination, B = auxiliary

        sc.close();
    }
}
