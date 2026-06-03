public class String_unthinkable {

    public static void main(String[] args) {

        String s = "shar";
        int k = 2;

        System.out.println("Original String : " + s);
        System.out.println();

        // Iterations
        for (int i = 0; i < s.length(); i++) {

            int index;

            // first k iterations -> move char at index 1
            // remaining iterations -> move char at index 0
            if (i < k) {
                index = 1;
            } else {
                index = 0;
            }

            char ch = s.charAt(index);

            // remove selected character
            String left = s.substring(0, index);
            String right = s.substring(index + 1);

            // add selected char at end
            s = left + right + ch;

            System.out.println(
                "Iteration " + (i + 1)
                + " : " + s
            );
        }

        System.out.println();
        System.out.println("Final String : " + s);

        int total = 0;

        // total += index * charValue
        for (int i = 0; i < s.length(); i++) {

            // a=1, b=2, c=3 ...
            int value = s.charAt(i) - 'a' + 1;

            int ans = i * value;

            System.out.println(
                i + " * " + s.charAt(i)
                + "(" + value + ") = " + ans
            );

            total += ans;
        }

        System.out.println();
        System.out.println("Total = " + total);
    }
}
    

