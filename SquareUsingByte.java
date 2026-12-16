
import java.util.Scanner;

public class SquareUsingByte {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number (0-127): ");
        byte num = sc.nextByte();

        int square = num * num;

        System.out.println("Number: " + num);
        System.out.println("Square: " + square);

        sc.close();
    }
}
