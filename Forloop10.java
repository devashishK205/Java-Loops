// Count digits in a number

public class Forloop10 {
    public static void main(String[] args) {
        int n = 12345;
        int count = 0;

        for(; n > 0; n /= 10) {
            count++;
        }

        System.out.println(count);
    }
}