import java.util.Scanner;
public class T1 {
    public static int factR(int n) {
        if(n <= 1){// when n=0,stop resursion
            return 1;
        }
        return n * factR(n-1);// start the resursion
    }

    public static void main(String[] args) {//main
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");// reminder
        int n = scan.nextInt();//read the int
        System.out.println(factR(n)); //n is the input from keyboard
    }

}