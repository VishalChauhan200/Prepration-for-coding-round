import java.util.Arrays;

public class anagram {
    public static void main(String[] args) {
        String s1 = "deepabc";
        String s2 = "peedabc";

        if(isAnagram(s1,s2)){
            System.out.println("The strings are anagrams.");
        }
        else{
            System.out.println("The strings are not anagrams.");
        }
    }
    static boolean isAnagram(String s1,String s2){

        if(s1.length() != s2.length()){
            return false;
        }
       
            char[] c1=s1.toCharArray();
            char[] c2=s2.toCharArray();
            Arrays.sort(c1);
            System.out.println(c1);
            Arrays.sort(c2);
            System.out.println(c2);

            return Arrays.equals(c1,c2);
            
            
    }
}
