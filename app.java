import java.util.*;
public class app {

    public String str = "vishal";

    void printfromclass(){
        System.out.println("hy this is"+ str);
    }
    
    public static void main(String[] args) {
        app obj  = new app();
        obj.printfromclass();
    }

    public class Inner{
    
    void printfromouter(){
        app obj =new app();
        
        System.out.println("hy"+ obj.str);
    }
    }
}
