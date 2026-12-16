import java.util.Scanner;

public class Task1 {

    public static int digitSum(int n, int[] calls) {
        calls[0]++;

        if (n == 0) {
            return 0;
        }

        return (n % 10) + digitSum(n / 10, calls);
    }

    public static void main(String[] args) {
        System.out.println("Enter the number: ");
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        int[] calls = {0};
        System.out.println("The result is " + digitSum(number, calls));
    }

}