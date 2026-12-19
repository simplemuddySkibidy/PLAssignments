package input_output;

import java.util.Scanner;

public class TaskF {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();

        int o = n%10;
        System.out.println(o);
    }
}