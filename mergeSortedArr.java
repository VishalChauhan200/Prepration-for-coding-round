import java.util.Arrays;

public class mergeSortedArr {
    public static void main(String[] args) {
        int nums1[]={1,2,3,0,0,0};
        int nums2[]={2,5,6};
        int n=3;
        int m=3;

        for(int i=m;i<m+n;i++){
            nums1[i]=nums2[i-n];
        }
        
        Arrays.sort(nums1);
        System.out.println(Arrays.toString(nums1));
    }
}
