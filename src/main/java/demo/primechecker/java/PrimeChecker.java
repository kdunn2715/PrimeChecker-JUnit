package demo.primechecker.java;
public class PrimeChecker {

    public boolean isPrime(int n) {

        // Kiểm tra số nhỏ hơn 2
        if (n < 2) {
            return false;
        }

        // Kiểm tra số nguyên tố
        for (int i = 2; i <= Math.sqrt(n); i++) {

            if (n % i == 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        PrimeChecker checker = new PrimeChecker();

        int[] numbers = {1, 2, 4, 7, 9, 13};

        for (int number : numbers) {

            if (checker.isPrime(number)) {
                System.out.println(number + " la so nguyen to");
            } else {
                System.out.println(number + " khong phai so nguyen to");
            }
        }
    }
}
