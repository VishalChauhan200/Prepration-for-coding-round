public class revers_str {
    public static void main(String[] args) {
        
        String str = "INTERVIEW";
        char[] c = str.toCharArray();
        for(int i = str.length()-1; i>=0; i--){
            c[i] = str.charAt(i);
            System.out.print(c[i]);
        }
    }
}
