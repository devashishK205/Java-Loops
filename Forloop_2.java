// print the table of a number input by the user. 

import java.util.Scanner;

public class Forloop_2 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a No. : ");
        int n = sc.nextInt();

        for(int i=1; i<=10; i++){
            int table = i*n;
            System.out.println(table);
        }
    }
}
