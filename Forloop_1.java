// print the sum of first n natural numbers n=4.

import java.util.Scanner;

public class Forloop_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter No. : ");
        int n = sc.nextInt();

        int sum = 0;
        for(int i=0; i<=n; i++){
            sum = sum + i;
        }
        System.out.print("sum of No.'s : " + sum);
    }
}
