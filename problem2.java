public class problem2{
    
    // Method to generate series of odd numbers
    public static String generateSeries(int a) {
        if (a <= 0) {
            return "";
        }
        
        StringBuilder series = new StringBuilder();
        for (int i = 0; i < a; i++) {
            if (i > 0) {
                series.append(", ");
            }
            series.append(2 * i + 1); // Formula for odd numbers: 2n+1
        }
        
        return series.toString();
    }
    
    // Main method to test the series generator
    public static void main(String[] args) {
        // Test cases
        for (int i = 1; i <= 5; i++) {
            System.out.println("Input a = " + i + ", Output: " + generateSeries(i));
        }
    }
}
