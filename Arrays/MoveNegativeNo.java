public class MoveNegativeNo{
    public static void main(String args[]){
        int arr[] = {1, -1, 2, 3, -4, -5};
        int temp[] = new int[arr.length];
        int k =0;
        
        //store negative no.
        for(int i=0; i<arr.length; i++){
            if(arr[i] < 0){
                temp[k] = arr[i];
                k++;
            }
        } 
        //store positive no.
        for(int i=0; i<arr.length; i++){
            if(arr[i] >= 0){
                temp[k] = arr[i];
                k++;
            }
        }
        for(int i=0; i<temp.length; i++){
            System.out.print(temp[i] + " ");
        }
    }
}