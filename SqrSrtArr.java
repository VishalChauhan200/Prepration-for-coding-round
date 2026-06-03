import java.util.Arrays;

public class SqrSrtArr {
    public static void main(String[] args) {
        int arr[] = {12,3,100,5,33,3,65};
        
        for(int i=0;i<arr.length;i++){
            arr[i]=arr[i]*arr[i];
            System.out.print(arr[i]+" ");
        }
        Arrays.sort(arr);
        System.out.println("\n"+Arrays.toString(arr));
    }
}
