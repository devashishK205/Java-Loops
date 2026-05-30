// print half pyramid pattern of
// 1
// 0 1 
// 1 0 1 
// 0 1 0 1 
// 1 0 1 0 1

import java.util.Scanner;
public class Forloop_6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter NO. : ");
        int m = sc.nextInt();

        for(int i=1; i<=m; i++){

            for(int j=1; j<=i; j++){
                
                int sum = i+j;
                if(sum % 2 == 0){
                    System.out.print("1 ");
                } else {
                    System.out.print("0 ");
                }
            
            }
            System.out.println();
        }
    }
}
