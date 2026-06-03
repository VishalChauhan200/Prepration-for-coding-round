public class reverse_string {
    public static void main(String[] args) {
        String str = "hello";
        
        //Appraoch 1
       /*  // char[] charr = str.toCharArray();

        // for(int i = charr.length-1;i>=0;i--){
        System.out.print(charr[i]);
         } */
        
        //Appraoch 2
        /*  for(int i = str.length()-1;i>=0;i--){
            System.out.print(str.charAt(i));
         } */

        //Approach 3
       /*  StringBuffer sb = new StringBuffer(str);
        System.out.print(sb.reverse()); */

        //Approach 4
        StringBuilder sbuBuilder = new StringBuilder(str);
        System.out.println(sbuBuilder.reverse());
    }
}
