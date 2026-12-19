package input_output;

import java.util.Scanner;

public class TaskU {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        long n = scanner.nextLong();
        long m = scanner.nextLong();

        System.out.println(1 + (n % m) * (m % n));
    }
}
