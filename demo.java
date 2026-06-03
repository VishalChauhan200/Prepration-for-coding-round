import java.util.Arrays;
import java.util.Scanner;

public class demo {

    public static void main(String[] args) {
    
    int arr []={54,2,2,3,5,4,4,55,559,5555,4554,54,5,44444,44,44,4444,44545554};

    int count=0;

    for(int i=0;i<arr.length;i++){
        int num =arr[i];
        int cd=0;

        while (num !=0){
            num=num/10;
            cd++;
        }
        if(cd%2==0){
            count++;
        }
        
    }
    System.out.println(count);
}
}

