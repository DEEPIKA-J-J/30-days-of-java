class Function {
    public static void main(String[] args) {
        // 1. No parameter and no return type
        printSum();

        // 2. No parameter and return type
        int sumWithNoParameters = sum();
        System.out.println("Sum: " + sumWithNoParameters);

        // 3. Parameters and no return type
        printSum(10, 20);

        // 4. Parameters and return type
        int total = add(10, 20);
        System.out.println("Sum: " + total);
    }

    // No parameter and no return type
    static void printSum() {
        int a = 10;
        int b = 20;
        System.out.println("Sum: " + (a + b));
    }

    // No parameter and return type
    static int sum() {
        int a = 10;
        int b = 20;
        return a + b;
    }

    // Parameters and no return type
    static void printSum(int a, int b) {
        System.out.println("Sum: " + (a + b));
    }

    // Parameters and return type
    static int add(int a, int b) {
        return a + b;
    }
}