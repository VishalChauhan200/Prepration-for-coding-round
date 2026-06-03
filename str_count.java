//count last word of string
public class str_count {

    public static void main(String[] args) {
        String str = " hy my name is vishal ";

        System.out.println(countthisstr(str));

    }
    static int countthisstr(String s){

        String str = s.trim();
        int count =0;
        for(int i = str.length()-1; i>=0; i--){
            if(str.charAt(i)!=' '){
                count ++;
            }else{
                break;
            }
        }
        return count;
    }
}