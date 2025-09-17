public class Problem3 {
    
    // Method to generate modified series
    public static String generateModifiedSeries(int a) {
        if (a <= 0) {
            return "";
        }
        
        // Determine the number of terms to generate
        int n;
        if (a % 2 == 0) {
            n = a - 1; // For even input, generate a-1 terms
        } else {
            n = a; // For odd input, generate a terms
        }
        
        // If n is 0 or negative after adjustment, return empty
        if (n <= 0) {
            return "";
        }
        
        StringBuilder series = new StringBuilder();
        for (int i = 0; i < n; i++) {
            if (i > 0) {
                series.append(", ");
            }
            series.append(2 * i + 1); // Formula for odd numbers: 2n+1
        }
        
        return series.toString();
    }
    
    // Main method to test the modified series generator
    public static void main(String[] args) {
        // Test cases
        for (int i = 1; i <= 6; i++) {
            System.out.println("Input a = " + i + ", Output: " + generateModifiedSeries(i));
        }
    }
}