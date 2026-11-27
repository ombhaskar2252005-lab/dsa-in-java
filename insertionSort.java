import java.util.*;
public class insertionSort {
    static void insertsort(int arr[]){
        int n = arr.length;
        for(int i =1; i<n; i++){
            int prev = i-1;
            int currval = arr[i];
            //shifting
            while(prev>=0 && currval < arr[prev]){
                arr[prev+1] = arr[prev];
                prev--;

            }
            // shift karne ke baad humare pass empty space ajata ha
            // empty space place pe currentvalue dal denge
            arr[prev+1] = currval;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i =0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        insertsort(arr);
        System.out.println("Printing the array: ");
        for(int i =0; i<n; i++){
            System.out.print(arr[i] + " ");
        }
        sc.close();
    }
}
