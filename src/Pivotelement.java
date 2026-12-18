public class Pivotelement {
    static int pivotelement(int [] arr){
        int n = arr.length;
        int[] left = new int[n];
        int[] right = new int[n];
        left[0] = 0;
       // right[0] = 0;

        for(int i=1;i<n;i++){
            left[i] = left[i-1] + arr[i-1];
        }
        right[0] = 0;
        for(int i=n-2;i>=0;i--){
            right[i] = right[i+1] + arr[i+1];
        }
        for(int i=0;i<n;i++){
            if(left[i]==right[i]){
                return i;
            }
        }
        return -1;

    }
    public static void main(){
        int arr[] = {1,2,0,3};
        System.out.println(pivotelement(arr));
    }
}
