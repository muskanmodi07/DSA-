//insertion sort
public class Insertionsort {
    static void insertionsort(int arr[]){
        int n = arr.length;
    for(int i=1;i<n;i++){
        int prev = i-1;
       // int curr = i;
        int currvalue = arr[i];
        while(prev>=0 && currvalue<arr[prev]){
            arr[prev+1] = arr[prev];
            prev--;
        }
        arr[prev+1] = currvalue;
    }
    }
    public static void main(String[] args){
        //int n = arr.length;
        int arr[] ={40,16,11,19,39,25,93};
        insertionsort(arr);
        for(int i=0;i< arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
