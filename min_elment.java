public class min_elment {
    public static void main(String[] args) {
        
        int arr[] = {1,3,57,78,8,7,6};
        int min =arr[0];
        int max =arr[0];
        for(int i = 1; i<arr.length;i++){
            if(arr[i]<min){
                min = arr[i];
            }
            else if(arr[i]>max){
                max =arr[i];
            }
        }
        System.out.println("mim :"+min);
        System.out.println("max :"+max);
    }
}
