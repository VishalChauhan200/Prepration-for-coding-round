public class RemoveSpecialChar {
    public static void main(String[] args) {
        String str = "@vi&s#h677a$l";

    String plainst = str.replaceAll("[^a-zA-Z]","");
    System.out.println(plainst);
    }
}
