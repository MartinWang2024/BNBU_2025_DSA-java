import java.util.Scanner;
public class EX2 {
    public static String binaryForm(int n) {
        if (n < 2) {// when n < 2
            return Integer.toString(n);
        }
        // to binary
        return binaryForm(n / 2) + (n % 2);// start the resursion
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");// reminder
        int n = scan.nextInt();//read the int
        System.out.println(binaryForm(n)); //n is the input from keyboard
    }

}