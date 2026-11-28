public class mergseSorting {
    static void merge(int arr[], int s, int mid, int end){
        int temp[] = new int[end-s+1];
        int i = s;
        int j = mid +1;
        int k=0;
        // compare element both halves
        while(i<=mid && j<= end){
            if(arr[i] <arr[j]){
                temp[k]=arr[i];
                i++;
            } else{
                temp[k] = arr[j];
                j++;
            }
            k++;
        }
        //copy remaining left elements
        while(i<= mid){
            temp[k] = arr[i];
            i++;
            k++;
        }
        // copy remaining right elements
        while(j<=end){
            temp[k] = arr[j];
            j++;
            k++;
        }
        //copy sorted elemnts back
        for(int x=0; x<temp.length; x++){
            arr[s+x]=temp[x];
        }
    }
    static void mergeSort(int arr[],int s,int end){
        if(s>= end){
            return;
        }
        int mid = s+(end-s)/2;
        mergeSort(arr, s, mid); //divide the left half
        mergeSort(arr, mid+1, end); //divide the right half
        merge(arr, s, mid, end);
    }
public static void main(String[] args) {
    int arr[]= {8,3,5,4,7,6,1,2};
    mergeSort(arr, 0, arr.length-1);
    for(int i =0; i<arr.length; i++){
        System.out.print(arr[i] + " ");
    }
}
}
