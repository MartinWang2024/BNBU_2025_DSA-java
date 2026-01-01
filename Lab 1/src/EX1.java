import java.util.Scanner;

public class EX1 {

    public static int reverseForm(int n) {
        if (n < 10 && n > -10) {
            return n;
        }
        int lastDigit = n % 10;// get the last num
        int remainingNumber = n / 10;// get the last num

        int reversedRemaining = reverseForm(remainingNumber);

        // get the digital
        int multiplier = 1;
        int temp = remainingNumber;
        while (temp != 0) {
            multiplier *= 10;
            temp /= 10;
        }

        // return
        return (lastDigit * multiplier) + reversedRemaining;
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");// reminder
        int n = scan.nextInt();//read the int

        System.out.println(reverseForm(n)); //n is the input from keyboard
    }

}