import java.util.*;

public class Problem4 {
    
    // Method to count multiples of numbers 1-9 in the input list
    public static Map<Integer, Integer> countMultiples(List<Integer> numbers) {
        Map<Integer, Integer> result = new HashMap<>();
        
        // Initialize the result map with divisors 1-9
        for (int i = 1; i <= 9; i++) {
            result.put(i, 0);
        }
        
        // Count multiples for each number in the input list
        for (int num : numbers) {
            for (int divisor = 1; divisor <= 9; divisor++) {
                if (num % divisor == 0) {
                    result.put(divisor, result.get(divisor) + 1);
                }
            }
        }
        
        return result;
    }
    
    // Main method to test the multiples counter
    public static void main(String[] args) {
        // Test case
        List<Integer> input = Arrays.asList(1, 2, 8, 9, 12, 46, 76, 82, 15, 20, 30);
        Map<Integer, Integer> result = countMultiples(input);
        
        // Print the result in the required format
        System.out.print("{");
        boolean first = true;
        for (int i = 1; i <= 9; i++) {
            if (!first) {
                System.out.print(", ");
            }
            System.out.print(i + ": " + result.get(i));
            first = false;
        }
        System.out.println("}");
    }
}