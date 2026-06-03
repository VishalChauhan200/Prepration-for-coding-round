public class SwapVowels {
    
    public static void main(String[] args) {
        
        String s = "Ice Cream";

        char[] c = s.toCharArray();

        int l = 0;
        int r = s.length() - 1;
        String vowels = "aeiouAEIOU";

        while(l<r){
            while(l<r && vowels.indexOf(c[l])==-1){
                l++;
            }
            while(l<r && vowels.indexOf(c[r])==-1){
                r--;
            }
            char temp = c[l];
            c[l] = c[r];
            c[r] = temp;
            l++;
            r--;
        }
        System.out.println(c);
    }
}
