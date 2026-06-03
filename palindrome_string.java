public class palindrome_string {
    public static void main(String[] args) {
        String str = "Maadam";

        System.out.println(palindromeStr(str));
    }

        static String palindromeStr(String s){
            String rev = "";
            for(int i = s.length()-1;i>=0;i--){
                rev += s.charAt(i);
            }
            if(s.toLowerCase().equals(rev.toLowerCase())){
                return "Palindrome String";
            }else{
                return "Not a Palindrome String";
        }
    }

    }
