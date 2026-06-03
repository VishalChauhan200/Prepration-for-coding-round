public class remo_ch {
    public static String remove(String s, char target) {
        if (s == null || s.isEmpty()) {
            return "";
        }
        char first = s.charAt(0);
        String rest = remove(s.substring(1), target);
        return first == target ? rest : first + rest;
    }

    public static void main(String[] args) {
        String input = "apple";
        char removeChar = 'p';
        System.out.println(remove(input, removeChar));
    }
}