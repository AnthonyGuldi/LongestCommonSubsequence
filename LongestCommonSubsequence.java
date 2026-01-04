import java.util.Scanner;

public class LongestCommonSubsequence {

    public static void main(String[] args) {
        //creates scanner for user input
        Scanner scanner = new Scanner(System.in);

        //gets first string from user
        System.out.print("Enter the first string: ");
        String s1 = scanner.nextLine();

        //gets second string from user
        System.out.print("Enter the second string: ");
        String s2 = scanner.nextLine();

        //converts strings to lowercase
        s1 = s1.toLowerCase();
        s2 = s2.toLowerCase();

        //finds lcs
        String lcs = findLCS(s1, s2);
        System.out.println("The Longest Common Subsequence is: " + lcs);

        //closes scanner
        scanner.close();
    }

    public static String findLCS(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();

        //dp table
        int[][] dp = new int[m + 1][n + 1];

        //build dp table
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        //reconstruct lcs from dp table
        StringBuilder lcs = new StringBuilder();
        int i = m, j = n;

        while (i > 0 && j > 0) {
            if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                lcs.append(s1.charAt(i - 1));
                i--;
                j--;
            } else if (dp[i - 1][j] >= dp[i][j - 1]) {
                i--;
            } else {
                j--;
            }
        }

        return lcs.reverse().toString();
    }
}