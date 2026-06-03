import java.util.HashSet;
import java.util.Set;

public class chk_n_dbl {
    public static void main(String[] args) {
        int arr[] = {10,2,5,3};

        Set<Integer> set = new HashSet<>();

        for(int i=0;i<arr.length;i++){
            if(set.contains(arr[i]*2) || (arr[i]%2==0 && set.contains(arr[i]/2))){
                System.out.println("true");
                return;
            }
            set.add(arr[i]);
        }
        System.out.println("false");
    }
}
