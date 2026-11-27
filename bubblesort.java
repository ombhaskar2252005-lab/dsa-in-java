import java.util.*;
public class bubblesort {
    static void bubble(int arr[]){
        int n = arr.length;
        for(int i =0; i<n-1; i++){
            for(int j =0; j< n-1-i; j++){
                if (arr[j] > arr[j+1]){
                    // swap
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
    }
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int arr[] = new int[n];
    for(int i =0; i<n; i++){
        arr[i] = sc.nextInt();
    }
    bubble(arr);
    // print wala loop
    for(int i =0; i<n; i++){
        System.out.print(arr[i] + " ");
    }
    sc.close();
}
}
