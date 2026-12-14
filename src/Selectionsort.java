//selection sort

public class Selectionsort {
    static void selectionsort(int arr[]){
        for(int i=0;i<arr.length-1;i++){
            int minindex =i;
            for(int j=i+1;j< arr.length;j++){
                if(arr[j]<arr[minindex]){
                    minindex =j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[minindex];
            arr[minindex] = temp;
        }
    }
    public static void main(){
        int arr[] ={5,8,6,9,3,4,1,2,7,0};
        selectionsort(arr);
        /*for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+ " ");
        }*/
        for(int i:arr){
            System.out.print(arr[i]+ " ");
        }
    }
}
