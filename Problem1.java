public class Problem1 {
    
    // Calculator class with basic operations
    static class Calculator {
        
        // Method to perform calculation based on operation type
        public double calculate(double a, double b, String operation) {
            switch (operation.toLowerCase()) {
                case "addition":
                case "add":
                case "+":
                    return add(a, b);
                case "subtraction":
                case "subtract":
                case "-":
                    return subtract(a, b);
                case "multiplication":
                case "multiply":
                case "*":
                    return multiply(a, b);
                case "division":
                case "divide":
                case "/":
                    return divide(a, b);
                default:
                    throw new IllegalArgumentException("Invalid operation: " + operation);
            }
        }
        
        private double add(double a, double b) {
            return a + b;
        }
        
        private double subtract(double a, double b) {
            return a - b;
        }
        
        private double multiply(double a, double b) {
            return a * b;
        }
        
        private double divide(double a, double b) {
            if (b == 0) {
                throw new ArithmeticException("Division by zero is not allowed");
            }
            return a / b;
        }
    }
    
    // Main method to test the calculator
    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        
        // Test cases
        double a = 10.5;
        double b = 5.5;
        
        System.out.println("Addition: " + calculator.calculate(a, b, "addition"));
        System.out.println("Subtraction: " + calculator.calculate(a, b, "subtraction"));
        System.out.println("Multiplication: " + calculator.calculate(a, b, "multiplication"));
        System.out.println("Division: " + calculator.calculate(a, b, "division"));
    }
}