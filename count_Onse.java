import java.util.*;
public class count_Onse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("n :");
        int n = sc.nextInt();
        System.out.println("arr :");
        int[] arr = new int[n];

        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        
        int max =0;
        int count=0;

        for(int i=0; i<arr.length;i++){

            if(arr[i]==1){
                count++;
                max =Math.max(max, count);
            } else{
                count=0;
            }
        }
        
        System.out.println("max :"+max);
    }
}
