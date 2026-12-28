import java.util.*;

public class conditionalstatement {
    public static void main(String agrs[]){
        int age = 16;
        if(age >= 18 ){
            System.out.println("adult : drive, vote");
        }
        if(age > 13 && age < 18){
            System.out.println("teenager");
        }
        else {
            System.out.println("not adult");
        }
    }
}

