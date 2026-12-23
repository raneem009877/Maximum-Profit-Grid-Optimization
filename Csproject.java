
package com.mycompany.csproject;
import java.util.Scanner;
public class Csproject {

    public static void main(String[] args) {
        

        Scanner input = new Scanner(System.in);

        // Read number of rows and columns
        System.out.print("Enter Rows Number: ");
        int n = input.nextInt();

        System.out.print("Enter Column Number: ");
        int m = input.nextInt();

        // Create the original grid
        int[][] grid = new int[n][m];

        // Read values into the grid
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.println("Enter Element: " + i + " " + j);
                grid[i][j] = input.nextInt();
            }
        }

        // Create DP table and parent table
        int[][] dp = new int[n][m];
        int[][] parent = new int[n][m];

        // Initialize parent table
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                parent[i][j] = -1;
            }
        }

        // Starting cell
        dp[0][0] = grid[0][0];

        // Fill DP table
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (i == 0 && j == 0) {
                    continue;
                }

                int best = Integer.MIN_VALUE;
                int previous = -1;

                // From above
                if (i > 0 && dp[i - 1][j] > best) {
                    best = dp[i - 1][j];
                    previous = 0;
                }

                // From left
                if (j > 0 && dp[i][j - 1] > best) {
                    best = dp[i][j - 1];
                    previous = 1;
                }

                // From diagonal
                if (i > 0 && j > 0 && dp[i - 1][j - 1] > best) {
                    best = dp[i - 1][j - 1];
                    previous = 2;
                }

                dp[i][j] = grid[i][j] + best;
                parent[i][j] = previous;
            }
        }

        // Print maximum profit
        System.out.println("Maximum profit: " + dp[n - 1][m - 1]);

        // Reconstruct the path
        int[] pathRows = new int[n + m];
        int[] pathCols = new int[n + m];

        int i = n - 1;
        int j = m - 1;
        int count = 0;

        while (i >= 0 && j >= 0) {

            pathRows[count] = i;
            pathCols[count] = j;
            count++;

            if (i == 0 && j == 0) {
                break;
            }

            if (parent[i][j] == 0) {
                i--;
            } else if (parent[i][j] == 1) {
                j--;
            } else if (parent[i][j] == 2) {
                i--;
                j--;
            }
        }

        // Print path in forward order
        System.out.print("Best path: ");

        for (int k = count - 1; k >= 0; k--) {
            char row = (char) ('A' + pathRows[k]);
            int column = pathCols[k] + 1;

            System.out.print(row + "" + column);

            if (k > 0) {
                System.out.print(" -> ");
            }
        }

        input.close();
    }
}
