import java.util.*;
public class str_palindrome {
    public boolean isPalindrome(String str){
        // if(str.length() <= 1 || str == null){
        //     return true;
        // }
        // if(str.charAt(0) != str.charAt(str.length()-1)){
        //     return false;
        // }
        // else{
        //     return isPalindrome(str.substring(1,str.length()-1));
        // }

        int i=0;
        int j=str.length()-1;
        int len = j-i+1;

        if(str == null || len <= 1){
            return true;
        }
        if(str.charAt(i) != str.charAt(j)){
            return false;
        }
        else{
            return isPalindrome(str.substring(i+1,j));
        }
    }
        public static void main(String [] args){
            str_palindrome sp = new str_palindrome();
            System.out.println(sp.isPalindrome("madam"));
            System.out.println(sp.isPalindrome("level"));
        System.out.println(sp.isPalindrome("hello"));
            
        }
    
}
