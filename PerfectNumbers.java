public class PerfectNumbers {

    static boolean isPerfect(int num) {
        int sum = 1;

        for (int i = 2; i <= num / 2; i++) {
            if (num % i == 0) {
                sum += i;
            }
        }

        return (num > 1 && sum == num);
    }

    public static void main(String[] args) {

        System.out.println("Perfect Numbers between 2 and 500 are:");

        for (int i = 2; i <= 500; i++) {
            if (isPerfect(i)) {
                System.out.println(i);
            }
        }
    }
}