// Find Largest Element in Array

public class Forloop13 {
    public static void main(String[] args) {
        int arr[] = {10, 50, 20, 90, 30};

        int max = arr[0];

        for(int i = 1; i < arr.length; i++) {
            if(arr[i] > max)
                max = arr[i];
        }

        System.out.println("Largest = " + max);
    }
}