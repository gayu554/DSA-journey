public class RemoveDuplicatesFromSortedA{
    public static void main(String args[]){
        int arr[] = {1, 1, 2, 2, 3, 4, 4, 5};
        int n = arr.length;
        int j = 0;
        for(int i = 0; i < n - 1; i++){
            if(arr[j] != arr[i + 1]){
                j++;
                arr[j] = arr[i+1];
            }
        }
        int k=j + 1;
        System.out.println("uniquie elements!");
        for(int i =0; i<k; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println("\nNumber of Unique Elements: " + k);
    }
}