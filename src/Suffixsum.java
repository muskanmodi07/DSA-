public class Suffixsum {
    static void suffixsum(int arr[]){
        int []suffix = new int[arr.length];
        int n = arr.length;
        suffix[n-1] = arr[n-1];
        for(int i=n-2;i>=0;i--){ //already calculated the suffix of last element which is 5 so we will start from n-2
            suffix[i] = suffix[i+1] + arr[i];
        }
        for(int i=0;i<suffix.length;i++){
            System.out.print(suffix[i]+" ");
        }
    }
    public static void main(){
        int arr[] ={1,2,3,4,5};
        suffixsum(arr);
    }
}
