//import java.util.*;

public class switchstatement {
    public static void main(String agrs[]){
        int number = 2;
        switch(number) {
            case 1 : System.out.println("samosa");
                     break;
            case 2 : System.out.println("burger");
                     break;
            case 3 : System.out.println("mango shake");
                     break;
            default : System.out.println("we wake up");
                
        }
    }
    
}
/*
In switch statement if one case is true then after that all case is automatically true so ,we use "break" keyword for stop it */
