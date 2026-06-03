public class count_Char {
    public static void main(String[] args) {
        String str = "hello world hello";
        int count = 0;

        for(int i = 0; i<str.length();i++){
            if(str.charAt(i) != ' '){
                count++;
            }
        }
        System.out.println("Number of characters in the string: " + count);
    }
}
