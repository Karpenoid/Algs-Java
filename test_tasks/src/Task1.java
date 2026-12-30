import java.math.BigInteger;
import java.util.Scanner;

public class Task1 {
    static BigInteger countExpressions(int n) {
        // count[k] is the answer for k pairs;
        // BigInteger is needed because the answer doesn't fit into long
        BigInteger[] count = new BigInteger[n + 1];
        count[0] = BigInteger.ONE; // an empty expression

        // Any expression looks like (A)B, where A and B are smaller correct expressions
        // A - everything inside the first pair of brackets, B - everything after it
        // pairs - number of pairs in the expression
        for (int pairs = 1; pairs <= n; pairs++) {
            BigInteger sum = BigInteger.ZERO;
            // Trying every possible number of pairs inside A
            // inside - number of pairs inside A (inside first pair of brackets)
            for (int inside = 0; inside < pairs; inside++) {
                // after - number of pairs inside B (after first pair of brackets)
                int after = pairs - 1 - inside; // pairs left for B
                // Multiplying because every variation of A can be combined with every variation of B
                // And adding it to the sum
                sum = sum.add(count[inside].multiply(count[after]));
            }
            count[pairs] = sum;
        }
        return count[n];
    }
    
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter N: ");

        if (!scanner.hasNextInt()) {
            System.out.println("N must be a non-negative integer");
            return;
        }
        int n = scanner.nextInt();
        if (n < 0) {
            System.out.println("N must be a non-negative integer");
            return;
        }
        System.out.println("Result: " + countExpressions(n));
    }
}
