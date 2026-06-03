//return the one time appear char index and if not -1
public class string {
    public static void main(String[] args) {
        int freq[] = new int[26];

        String str = "helloworldhello";

        for(int i =0 ; i<str.length();i++){
            freq[str.charAt(i) - 'a']++;
        }
        int ans = -1;
        for(int i = 0; i<str.length();i++){
            if(freq[str.charAt(i) - 'a'] == 1){
                ans=i;
                break;
            }
        }
        System.out.println(ans);
    }
}
