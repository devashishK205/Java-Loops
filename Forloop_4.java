// *****
// *   *
// *   *
// *****    
// print this pattern hollow rectangle

public class Forloop_4 {
    public static void main(String[] args) {

        int m = 4;  // rows
        int n = 5;  // columns

        for (int i = 1; i <= m; i++) {       // loop for rows
            for (int j = 1; j <= n; j++) {   // loop for columns
                if (i == 1 || i == m || j == 1 || j == n) {
                    System.out.print("*");   // print star
                } else {
                    System.out.print(" ");   // print space
                }
            }
            System.out.println();
        }
    }
}

