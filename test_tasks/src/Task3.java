import java.math.BigInteger;

public class Task3 {
    // Function to calculate the sum of the digits of n!
    static int factorialSum(int n) {
        // Creating a BigInteger to hold the factorial value,
        // 100! doesn't fit into long
        BigInteger factorial = BigInteger.ONE;
        // Calculating n! using a loop. 
        // Starting from 2 because multiplying by 1 doesn't change anything
        for (int i = 2; i <= n; i++) {
            factorial = factorial.multiply(BigInteger.valueOf(i));
        }

        int sum = 0;
        // Iterating through each digit of the factorial value, 
        // converting it to a character array
        for (char digit : factorial.toString().toCharArray()) {
            // Converting char to int type and adding it to the sum
            sum += digit - '0';
        }
        return sum;
    }
    public static void main(String[] args) {
        System.out.println("Result: " + factorialSum(100));
    }
}
