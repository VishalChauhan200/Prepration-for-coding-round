import java.util.*;

public class rmvDupFrmArr {
    public static void main(String[] args) {
        int arr[] ={0,1,1,1,2,2,3,3,4};
        
        LinkedHashSet<Integer> set =new LinkedHashSet<>();

        for(int i=0;i<arr.length;i++){
            set.add(arr[i]);
        }

        int res[]=new int[arr.length];
        int i=0;
        for(Integer x:set){
            res[i]=x;
            i++;
        }

        System.out.println(Arrays.toString(res));
        System.out.println(res.length);
    }
}
