// print the table of a number input by the user. 

import java.util.Scanner;

public class Whileloop_2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a No. : ");
        int n = sc.nextInt();

        int i = 1;  // initialization

        while (i <= 10) {  // condition
            int table = i * n;
            System.out.println(table);
            i++;  // increment
        }
    }
}
