import java.util.*;
public class array_input {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Type n-");
        
        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i =0; i< n ; i++){
            arr[i] = sc.nextInt();
            
        }
        
        System.out.print("arr-");

        int sum =0;
        for(int num : arr){
            System.out.print(num);
            sum += num;
        }
        System.out.println("\nsum :"+sum);
    }
}