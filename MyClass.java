import java.util.*;
public class MyClass{
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        sc.nextLine();
        String s=sc.nextLine();
        int c=0;
        String arr[]=s.split(" ");
        for(int i=0;i<arr.length;i++){
            int nn=Integer.parseInt(arr[i]);
            if(n<=nn){
                c++;
            }
        }

        System.out.println(c);
        sc.close();
    }
}
