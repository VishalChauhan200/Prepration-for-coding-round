import java.util.Arrays;

public class DuplicateZero {
    public static void main(String[] args) {
        int arr []={1,0,2,3,0,0,4,5,0,1,5,4,3,3,36,5,2,6};

        for(int i=0;i<arr.length;i++){
            if(arr[i]==0){
                for(int j=arr.length-1;j>i;j--){
                    arr[j]=arr[j-1];
                }
                i++;
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}
