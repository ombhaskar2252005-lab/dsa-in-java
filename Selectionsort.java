import java.util.*;
public class Selectionsort{
    static void Selection(int arr[]){
        int n = arr.length;
        // outer loop for rounds
        for(int i =0; i<n-1; i++){
            int minIndex = i;
            // inner loop which compare arr[j] and arr[minIndex]
            for(int j =i+1; j<n; j++){
                if(arr[j] < arr[minIndex]){
                    minIndex = j;
                }
            }
            // After comparison minimum value ko sahi position deni ha
            int temp = arr[i];
            arr[i]= arr[minIndex];
            arr[minIndex] = temp;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i =0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        Selection(arr);
        for(int i =0; i<n; i++){
            System.out.print(arr[i] + " ");
        }
        sc.close();
    }
}