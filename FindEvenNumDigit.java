public class FindEvenNumDigit {
    public static void main(String[] args) {
        int arr[] = {12,4,51,623,5333,7,6,5,65};
        
        int cd=0;

        for(int i=0;i<arr.length;i++){
        
            if((arr[i]+"").length()%2==0){
                cd++;
            }
        }
        
        System.out.println(cd);
    }
}
