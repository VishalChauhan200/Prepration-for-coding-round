public class max_consecutive {

    public static void main(String[] args) {
        
        int arr[]= {1,0,1,1,0,1};
        int max=0;
    

        for(int i=0;i<arr.length;i++){
            int zero=0;
            for(int j=i;j<arr.length;j++){
                if(arr[j]==0){
                    zero+=1;
                }
                if(zero>1){

                    break;
                }
                max=Math.max(max, j-i+1);
            }
        }
        System.out.println(max);
    }
}