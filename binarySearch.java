import java.util.*;;
public class binarySearch {
    static int binary(int arr[], int target){
        int n = arr.length;
        int start=0;
        int end = n-1;
        while(start<=end){
            int mid = (start+end)/2;
            if(arr[mid] == target){
                return mid;
            }
            else if(arr[mid] <target){
                start = mid+1;
            }
            else{
                end = mid-1;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i =0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter the target");
        int target = sc.nextInt();
        int result = binary(arr, target);
        System.out.println("Index: " + result);
        sc.close();
    }
}
