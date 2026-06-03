public class recursion {
    public static int ans=0;
    public static void sum(int n[] ,int i){
    
        if(i>4){
            return;
        }
        ans =Math.max(n[i], ans);
        System.out.println(ans);
        sum(n, i+1);
        
    }
    public static void main(String[] args) {
        int n[] = {1,20,3,4,5};
        sum(n,0);
        System.out.println("max : "+ans);
    }
}
