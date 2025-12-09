public class Factorial {
    public static int factorial(int n) {
        if (n <= 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }

    public static void main(String[] args) {
        System.out.println("factorial(1) -> " + factorial(1));
        System.out.println("factorial(2) -> " + factorial(2));
        System.out.println("factorial(3) -> " + factorial(3));
    }
}
