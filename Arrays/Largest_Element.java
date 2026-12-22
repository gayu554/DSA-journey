public class Largest_Element{
    public static void main(String args[]){

        int arr[] = { 1, 3, 5, 7, 9, 2, 4, 6, 8, 0 };
        int largest = arr[0];
        for(int i=0; i<arr.length; i++){
            if(arr[i]>largest){
                largest = arr[i];

            }
        }
        System.out.println("The largest element in the array is: " + largest);
    }
}