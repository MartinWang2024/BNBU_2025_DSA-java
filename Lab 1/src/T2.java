import java.util.Scanner;

public class T2 {
    public static int GCD(int x, int y) {
        if (y == 0) {//when y = 0, stop resursion
            return x;
        }
        return GCD(y, x % y);// calculate the truth
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");//reminder
        int x = scan.nextInt();// get x
        int y = scan.nextInt();// get y


        System.out.println(GCD(x, y)); // x, y are the inputs from keyboard
    }

}